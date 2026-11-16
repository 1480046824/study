"""
bert_classifer模型构建：教师蒸馏模型
"""
from torch import nn
from config import *

# todo 1.创建配置文件对象.
cfg = Config()

# todo 2. 定义BERT分类模型(继承nn.Module), 实现自定义神经网络.
class BertClassifier(nn.Module):
    """
    BERT + 全连接层的分类模型。
    """
    # todo 2.1 模型初始化 -> 加载预训练BERT并定义分类层.
    def __init__(self):
        """
        初始化模型，包括BERT和全连接层。
        """
        # 1. 初始化父类成员.
        super(BertClassifier, self).__init__()
        # 2. 加载预训练的BERT模型.
        self.bert = cfg.bert_model
        # 3. 定义全连接层 -> 分类层, 输入为BERT隐藏层维度(768), 输出为类别数量(10)
        self.fc = nn.Linear(cfg.bert_config.hidden_size,cfg.num_classes)

    #todo 2.2前向传播
    def forward(self,input_ids, attention_mask, return_hidden=False):
        # 1. 将tokenID 和 注意力掩码 输入BERT模型, 获取模型输出(包含last_hidden_state, pooler_output等...)
        # input_ids形状是: [batch_size, max_length]
        # attention_mask形状是: [batch_size, max_length]
        _, pooled = self.bert(input_ids=input_ids, attention_mask=attention_mask, return_dict=False)
        # 2. 取BERT的 pooler_output([CLS] token的隐藏状态, 经过一层全连接 + Tanh激活)作为句子整体表示, 输入分类层.
        out = self.fc(pooled)
        # 3. 返回结果: 模型蒸馏需调整forward返回值部分，增加pool层输出
        if return_hidden:
            return out, pooled  # 返回logits和隐藏状态
        return out



