"""
bilstm_classifier模型构建:学生蒸馏模型
"""

# todo 1.创建配置文件对象.
from torch import nn

from config import Config

cfg = Config()

#todo 2.模型蒸馏定义BiLSTM + 全连接层的分类模型，作为学生模型
class BiLSTMClassifier(nn.Module):
    def __init__(self,embed_size=cfg.embed_size, hidden_size=cfg.hidden_size_lstm, num_layers=cfg.num_layers, num_classes=cfg.num_classes, dropout=cfg.dropout):
        super(BiLSTMClassifier, self).__init__()
        #定义词嵌入层[vocab_size,embed_size] vocab_size: BERT分词器词汇表（vocab.txt）里的总词表大小
        self.embedding = nn.Embedding(cfg.tokenizer.vocab_size, embed_size)
        #定义双向长短时记忆序列模型（LSTM）
        # 第1个参数：输入数据尺寸-特征维度
        # 第2个参数：输出数据尺寸 6个特征（可认为是6个神经元）
        # 第3个参数：隐藏层个数（隐藏层个数*方向数-（单向或者双向））
        # 第4个参数：输入和输出张量的顺序 -> 批次优先(True)
        # 第5个参数: 是否双向 -> 双向LSTM(True)
        # 第6个参数： LSTM 的层与层之间随机失活
        self.lstm = nn.LSTM(embed_size, hidden_size, num_layers, batch_first=True, bidirectional=True, dropout=dropout)
        self.hidden_projection = nn.Linear(hidden_size * 2, 768)  # 映射到BERT隐藏状态维度
        #定义随机失活层
        self.dropout = nn.Dropout(dropout)
        #定义全连接层：参1: 输入维度, 双向LSTM输出维度翻倍(hidden_size_lstm * 2)
        self.fc = nn.Linear(hidden_size * 2 , num_classes)

    def forward(self, input_ids, attention_mask, return_hidden=False):
        #嵌入层
        embedding = self.embedding(input_ids)

        # 使用 attention_mask 掩码填充 token 的嵌入（核心处理）
        attention_mask = attention_mask.unsqueeze(-1)  # 在最后增加一个维度 -> [batch_size, seq_len, 1]
        embedding = embedding * attention_mask  # 将填充 token 的嵌入置为 0

        #LSTM层
        lstm_out, (hidden, cn) = self.lstm(embedding)

        # 取最后一时间步的隐藏状态（填充 token 已置 0，无需再次处理）
        hidden = lstm_out[:, -1, :]  # [batch_size, hidden_size*2]

        #Dropout 和全连接层
        hidden = self.dropout(hidden)
        logits = self.fc(hidden)
        if return_hidden:
            projected_hidden = self.hidden_projection(hidden)  # 映射到768维
            return logits, projected_hidden
        return logits