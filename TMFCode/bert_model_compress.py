"""
模型压缩的四种主流技术：

    Pruning 剪枝：

        剪枝是一种减少深度神经网络参数数量的强大技术。在 深度神经网络中，许多参数是冗余的，因为它们在训练期间贡献不大。因此，在训练之后，可以从网络中删除这些参数，而对准确性的影响很小。

    Quantization 量化：

        在 深度神经网络模型 中，权重存储为 32 位浮点数，即fp32。量化通过减少每个权重所需的位数来压缩原始网络。例如，权重可以量化为 fp16 位、int8 位甚至 int4 位。通过减少使用的位数，可以显著减小 DNN 的大小,且加速推理速度。

    Knowledge distillation 知识蒸馏：

        在知识蒸馏中，在大型数据集上训练大型复杂模型。当这个大模型可以泛化并进行推理时，使其知识转移到较小的网络。较大的模型称为教师模型，较小的网络称为学生网络。

    Low-rank factorization 低秩因式分解:

        低秩因式分解通过采用矩阵分解来识别深度神经网络的冗余参数。当需要减小模型大小时，低秩因式分解技术通过将大型矩阵分解为较小的矩阵来提供帮助。
"""
from torch import nn
from torch.optim import AdamW
from bilstm_classifer_model import BiLSTMClassifier
from utils import *

import torch.nn.utils.prune as prune
import torch.nn.functional as F
# 初始化配置



def model_quantization():
    """
    使用Pytorch的动态量化(Dynamic Quantization)实现bert模型量化(量化需要在cpu中完成，所以需要把设备信息设置为cpu.)
    """
    # 加载模型
    model = BertClassifier()
    model.load_state_dict(torch.load(cfg.rf_bert_model_save_path, weights_only=True,
                                     map_location='cpu'))  # map_location指定映射到哪个设备上，cpu或gpu
    # 模型量化:模型中的所有Linear层变成了DynamicQuantizedLinear层
    quantize_model = torch.quantization.quantize_dynamic(model, {torch.nn.Linear}, dtype=torch.qint8)
    print(quantize_model)
    # 构建测试数据
    _, test_dataloader, _ = build_dataloader()
    # 模型评估
    """
    测试集F1: 0.9302, 准确率: 0.9303, 精确率: 0.9309, 召回率: 0.9303
    """
    report, f1, acc, precision, recall = model2dev(quantize_model, test_dataloader, cfg.device)
    print(f'测试集F1: {f1:.4f}, 准确率: {acc:.4f}, 精确率: {precision:.4f}, 召回率: {recall:.4f}\n')
    # 模型保存
    torch.save(quantize_model, cfg.rf_bert_quantize_model_save_path)


def model_prune():
    """
    BERT 全局非结构化剪枝：对所有 encoder 层注意力权重剪枝 30%，L1 范数。
    """
    # 加载模型
    prune_model = BertClassifier()
    prune_model.load_state_dict(torch.load(cfg.rf_bert_model_save_path, weights_only=True, map_location=cfg.device),
                                strict=False)  # 忽略权重字典和模型结构之间不匹配的键
    # 全局非结构化剪枝：所有 encoder 层 query 权重 30%
    parameters_to_prune = [
        (prune_model.bert.encoder.layer[i].attention.self.query, 'weight') for i in range(12)
    ]
    prune.global_unstructured(
        parameters_to_prune,
        pruning_method=prune.L1Unstructured,
        amount=0.3,
    )
    for module, param in parameters_to_prune:
        prune.remove(module, param)
    print(prune_model.bert.encoder.layer[0].attention.self)
    # 构建测试数据
    _, test_dataloader, _ = build_dataloader()
    # 模型评估
    """
    测试集F1: 0.9355, 准确率: 0.9355, 精确率: 0.9360, 召回率: 0.9355,稀疏度: 0.3000
    """
    report, f1, acc, precision, recall = model2dev(prune_model, test_dataloader, cfg.device)
    sparsity = compute_sparsity(prune_model)
    print(
        f'测试集F1: {f1:.4f}, 准确率: {acc:.4f}, 精确率: {precision:.4f}, 召回率: {recall:.4f},稀疏度: {sparsity:.4f}\n')
    # 模型保存
    # torch.save(prune_model, cfg.rf_bert_prune_model_save_path)
    torch.save(prune_model.state_dict(), cfg.rf_bert_prune_model_save_path)#只保存权重

def model_distill(teacher_model, student_model, train_loader, dev_loader, num_epochs, learning_rate, device,
                             save_path):
    """
         训练学生模型（BiLSTM）使用硬标签蒸馏，学习教师模型（BERT）的预测类别
         训练学生模型（BiLSTM）使用软标签蒸馏，结合教师模型（BERT）的概率分布和预测类别。
         训练学生模型（BiLSTM）使用中间层蒸馏，结合教师模型（BERT）的提取特则思路

        Args:
            teacher_model: 教师模型（BERT），提供硬标签。
            student_model: 学生模型（BiLSTM），需要学习教师模型的预测。
            train_loader: 训练数据加载器，提供训练数据批次。
            dev_loader: 验证数据加载器，提供验证数据批次。
            num_epochs: 训练的总轮数（epoch 数量）。
            learning_rate: 学习率，控制优化器更新步长。
            device: 训练设备（"cuda" 或 "cpu"）。
            save_path: 模型保存路径，保存最佳模型权重。
    """
    # 模型移动到指定设备
    student_model.to(device)
    teacher_model.to(device)
    # 初始化最优F1分数, 用于筛选性能最好的模型 -> 初始化值为0, 后续更新.
    best_f1 = 0.0
    #初始化早停耐心值
    epochs_no_improve = 0
    # 定义优化器和损失函数
    optimizer = AdamW(student_model.parameters(), lr=learning_rate)
    criterion = nn.CrossEntropyLoss()  # 交叉熵损失，用于硬标签损失
    # 遍历训练轮次
    for epoch in range(num_epochs):
        # 累计训练损失
        total_loss = 0
        # 存储训练集预测和真实标签
        train_predicts, train_labels = [], []
        # 学生模型设置为训练模式，老师模型设置为评估模式
        student_model.train()
        teacher_model.eval()
        # 遍历DataLoader 进行蒸馏
        for i, batch in enumerate(
                tqdm(train_loader, f"Distillation Epoch {epoch + 1}/{num_epochs}", ncols=120)):
            # 提取批次数据并移动到设备
            input_ids, attention_mask, labels = batch
            input_ids = input_ids.to(device)
            attention_mask = attention_mask.to(device)
            labels = labels.to(device)
            # 梯度清零
            optimizer.zero_grad()
            # 禁止梯度计算
            with torch.no_grad():
                # 获取教师模型的硬标签（logits 的形状是 [batch_size, num_classes]）
                teacher_logits, teacher_hidden = teacher_model(input_ids, attention_mask,return_hidden=True)
                teacher_predicts = torch.argmax(teacher_logits, dim=1)
            # 获取学生模型的logits
            student_logits, student_hidden = student_model(input_ids, attention_mask,return_hidden=True)
            student_predicts = torch.argmax(student_logits, dim=1)
            #  计算软标签损失（KL 散度）
            teacher_probs = F.softmax(teacher_logits / cfg.T, dim=1)   # 教师模型的概率分布
            student_probs = F.log_softmax(student_logits / cfg.T, dim=1)   # 学生模型的概率分布
            soft_loss = F.kl_div(student_probs, teacher_probs, reduction='batchmean') * (cfg.T * cfg.T)
            #计算硬标签损失(交叉熵，使用教师模型的预测)
            hard_loss = criterion(student_logits, labels)
            #计算中间层损失(MSE,均方误差)
            feature_loss = F.mse_loss(student_hidden, teacher_hidden)
            # 总损失：最终 Loss = 软标签 + 硬标签 + 中间层特征
            loss = cfg.alpha * soft_loss + (1 - cfg.alpha) * hard_loss + cfg.beta * feature_loss
            # 反向传播
            loss.backward()
            # 参数更新
            optimizer.step()
            # 累计损失
            total_loss += loss.item()
            # 存储预测和真实标签，用于计算训练集指标
            train_predicts.extend(student_predicts.cpu().tolist())
            train_labels.extend(labels.cpu().tolist())
            # 每 10 个批次或非空批次时，打印训练信息并评估验证集
            if (i + 1) % 10 == 0 or i == len(train_loader) - 1:
                # 计算训练集指标: 准确率, Macro-F1值.
                acc = accuracy_score(train_predicts, train_labels)
                f1 = f1_score(train_predicts, train_labels, average='macro')
                # 计算当前平均损失
                avg_loss = total_loss / (i % 10 + 1)
                print(f'\n轮次: {epoch + 1}, 批次: {i + 1}, 损失: {avg_loss:.4f}, acc准确率: {acc:.4f}, F1: {f1:.4f}')
                # 重置累计损失, 预测标签和真实标签
                total_loss, train_predicts, train_labels = 0.0, [], []
        #模型评估
        """
        测试集F1: 0.8312, 准确率: 0.8331, 精确率: 0.8389, 召回率: 0.8309
        """
        report, f1, acc, precision, recall = model2dev(student_model, dev_loader, device)
        print(f'\n轮次: {epoch + 1},验证集F1: {f1:.4f}, 准确率: {acc:.4f}, 精确率: {precision:.4f}, 召回率: {recall:.4f}\n')
        # 保存最佳模型并检查早停
        if f1 > best_f1:
            # 更新历史最佳F1值.
            best_f1 = f1
            #保存模型
            torch.save(student_model.state_dict(),save_path)
            print(f'模型保存成功, 当前的F1值: {f1:.4f}\n\n')
            #重置早停耐心值
            epochs_no_improve = 0
        else:
            #累计早停耐心值
            epochs_no_improve += 1
            print(f"Dev F1 未提升，当前未提升 epoch 数: {epochs_no_improve}/{cfg.patience}")
            if epochs_no_improve > cfg.patience:
                print(f"早停触发！Dev F1 在 {cfg.patience} 个 epoch 内未提升，停止训练。")
                break
        # 重置模型为训练模式.
        student_model.train()

def compute_sparsity(model):
    """计算所有 encoder 层 query 权重的稀疏度"""
    total_params = 0
    zero_params = 0
    for i in range(12):
        weight = model.bert.encoder.layer[i].attention.self.query.weight
        total_params += weight.numel()
        zero_params += (weight == 0).sum().item()
    return zero_params / total_params if total_params > 0 else 0


if __name__ == '__main__':
    # # 模型量化
    # model_quantization()
    # # 模型剪枝
    # model_prune()
    #构建数据加载器
    train_dataloader, test_dataloader, dev_dataloader = build_dataloader()
    #加载教师模型
    teacher_model = BertClassifier()
    teacher_model.load_state_dict(torch.load(cfg.rf_bert_prune_model_save_path, map_location=torch.device(cfg.device), weights_only=True))
    # 模型蒸馏
    model_distill(teacher_model,BiLSTMClassifier(),train_dataloader,dev_dataloader,cfg.num_epochs,cfg.learning_rate,cfg.device,cfg.rf_bilstm_model_save_path)
