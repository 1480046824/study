"""
用于 实现bert模型训练 和 保存模型的动作.
"""
from sklearn.metrics import accuracy_score, f1_score
from torch import nn
from torch.optim import AdamW
from tqdm import tqdm

import utils
from bert_classifier_model import BertClassifier
from config import *

#todo 0.创建配置文件对象.
cfg = Config()

#todo 1.训练函数实现
def model2train():
    """
    训练 BERT 分类模型并在验证集上评估，保存最佳模型。

    Args：
        无显式参数，所有配置通过全局 conf 对象获取。

    Returns：
        无返回值，训练过程中保存最佳模型到指定路径。
    """
    #1.定义模型和超参数
    model = BertClassifier()            #初始化 BERT 分类模型
    learning_rate = cfg.learning_rate   #学习率
    num_epochs = cfg.num_epochs         #训练的轮数
    device =cfg.device                  #设备配置
    #将模型移动到指定设备（GPU 或 CPU）
    model.to(device)
    #初始化最优F1分数, 用于筛选性能最好的模型 -> 初始化值为0, 后续更新.
    best_f1 = 0.0

    #2 加载训练、测试和验证数据集的 DataLoader
    train_dataloader, test_dataloader, dev_dataloader = utils.build_dataloader()
    #3定义优化器和损失函数
    optimizer = AdamW(model.parameters(), lr=learning_rate)
    criterion = nn.CrossEntropyLoss()
    #4.遍历每个训练轮次
    for epoch in range(num_epochs):
        #设置模型为训练模式
        model.train()
        #累计训练损失
        total_loss = 0
        #存储训练集预测和真实标签
        train_predicts, train_labels = [], []
        #5.遍历训练 DataLoader 进行模型训练;tqdm的ncols参数作用：固定宽度（因为Pycharm不支持动态刷新,固定宽度强制让 tqdm 只在一行内原地刷新）
        for i,batch in enumerate(tqdm(train_dataloader,f"Bert Classifier Training Epoch {epoch + 1}/{num_epochs}....",ncols=120)):
            #5.1提取批次数据并移动到设备
            input_ids, attention_mask, labels = batch
            input_ids = input_ids.to(device)
            attention_mask = attention_mask.to(device)
            labels = labels.to(device)
            # 5.2梯度清零optimizer.zero_grad()
            optimizer.zero_grad()
            # 5.3前向传播得到预测值
            logits = model(input_ids, attention_mask)
            # 5.2计算损失
            loss = criterion(logits, labels)
            # 5.4反向传播
            loss.backward()
            # 5.5参数更新
            optimizer.step()
            #5.6累计损失
            total_loss += loss.item()
            #5.7获取预测结果（logits 的形状是 [batch_size, num_classes]）
            predicts = torch.argmax(logits, dim=1)
            #5.8存储预测和真实标签，用于计算训练集指标
            train_predicts.extend(predicts.cpu().tolist())
            train_labels.extend(labels.cpu().tolist())

            #6.每 10 个批次或非空批次时，打印训练信息并评估验证集
            if (i + 1) % 10 == 0 or i == len(train_dataloader) - 1:
                # 6.1计算训练集指标: 准确率, Macro-F1值.
                acc = accuracy_score(train_labels, train_predicts)
                f1 = f1_score(train_labels, train_predicts, average='macro')
                # 6.2计算当前累计的平均损失: 总损失 / 累计批次数量
                avg_loss = total_loss / (i % 10 + 1 )
                print(f'\n轮次: {epoch + 1}, 批次: {i + 1}, 损失: {avg_loss:.4f}, acc准确率: {acc:.4f}, F1: {f1:.4f}')
                #6.3重置累计损失, 预测标签和真实标签
                total_loss, train_predicts, train_labels = 0.0, [], []

            #7.每完成5%个train_dataloader批次或者轮次末尾,在验证集评估模型并保存最优模型.
            if(i + 1) % int(len(train_dataloader)/20) == 0 or i == len(train_dataloader) - 1:
                # 6.6.1 调用验证函数.
                """
                验证集F1: 0.9343, 准确率: 0.9343, 精确率: 0.9349, 召回率: 0.9343
                """
                report, f1, acc, precision, recall = utils.model2dev(model, dev_dataloader, cfg.device)
                print(f'验证集F1: {f1:.4f}, 准确率: {acc:.4f}, 精确率: {precision:.4f}, 召回率: {recall:.4f}\n')
                # 6.6.3 重置模型为训练模式.
                model.train()
                # 6.6.4 保存最优模型, 保存条件: 当前验证集F1值 > 最优F1值.
                if f1 > best_f1:
                    # 更新历史最佳F1值.
                    best_f1 = f1
                    # 保存模型.
                    torch.save(model.state_dict(), cfg.rf_bert_model_save_path)
                    print(f'模型保存成功, 当前的F1值: {f1:.4f}\n\n')

if __name__ == '__main__':
    model2train()



