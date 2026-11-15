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
from utils import *
import torch.nn.utils.prune as prune
# 初始化配置
cfg = Config()

"""
使用Pytorch的动态量化(Dynamic Quantization)实现bert模型量化(量化需要在cpu中完成，所以需要把设备信息设置为cpu.)
"""
def model_quantization():
    #加载模型
    model = BertClassifier()
    model.load_state_dict(torch.load(cfg.rf_bert_model_save_path,weights_only=True,map_location='cpu'))#map_location指定映射到哪个设备上，cpu或gpu
    #模型量化:模型中的所有Linear层变成了DynamicQuantizedLinear层
    quantize_model = torch.quantization.quantize_dynamic(model, {torch.nn.Linear}, dtype=torch.qint8)
    print(quantize_model)
    #构建测试数据
    _, test_dataloader, _ = build_dataloader()
    #模型评估
    """
    测试集F1: 0.9302, 准确率: 0.9303, 精确率: 0.9309, 召回率: 0.9303
    """
    report, f1, acc, precision, recall = model2dev(quantize_model, test_dataloader, cfg.device)
    print(f'测试集F1: {f1:.4f}, 准确率: {acc:.4f}, 精确率: {precision:.4f}, 召回率: {recall:.4f}\n')
    #模型保存
    torch.save(quantize_model,cfg.rf_bert_quantize_model_save_path)

"""
BERT 全局非结构化剪枝：对所有 encoder 层注意力权重剪枝 30%，L1 范数。
"""
def model_prune():
    #加载模型
    prune_model = BertClassifier()
    prune_model.load_state_dict(torch.load(cfg.rf_bert_model_save_path,weights_only=True,map_location=cfg.device),strict=False)#忽略权重字典和模型结构之间不匹配的键
    #全局非结构化剪枝：所有 encoder 层 query 权重 30%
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
    #模型评估
    """
    测试集F1: 0.9355, 准确率: 0.9355, 精确率: 0.9360, 召回率: 0.9355,稀疏度: 0.3000
    """
    report, f1, acc, precision, recall = model2dev(prune_model, test_dataloader, cfg.device)
    sparsity = compute_sparsity(prune_model)
    print(f'测试集F1: {f1:.4f}, 准确率: {acc:.4f}, 精确率: {precision:.4f}, 召回率: {recall:.4f},稀疏度: {sparsity:.4f}\n')
    #模型保存
    torch.save(prune_model,cfg.rf_bert_prune_model_save_path)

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
    #模型量化
    model_quantization()
    #模型剪枝
    model_prune()
