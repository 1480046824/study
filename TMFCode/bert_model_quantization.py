"""
使用Pytorch的动态量化(Dynamic Quantization)实现bert模型量化(量化需要在cpu中完成，所以需要把设备信息设置为cpu.)
"""
import torch

from bert_classifier_model import BertClassifier
from config import Config
from utils import *
#初始化配置
cfg = Config()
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

