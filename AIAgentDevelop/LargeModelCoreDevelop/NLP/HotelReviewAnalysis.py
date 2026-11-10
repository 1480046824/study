"""
  基于LSTM框架, 完成酒店评论情感分析系统
  任务类型:
    二分类任务  0 -> 差评,  1 -> 好评
  核心模型:
    LSTM 长短时记忆结构

【案例】酒店评论分析系统
"""
import jieba
import numpy as np
import pandas as pd
import torch
from sklearn.metrics import accuracy_score, f1_score, recall_score, precision_score
from sklearn.model_selection import train_test_split
from sympy import false
from torch import nn
from torch.utils.data import Dataset, DataLoader

# todo 0.定义变量, 记录 超参数
MAX_VOCAB_SIZE = 10000  # 词表最大容量: 保留出现概率最高的10000个词
MAX_LEN = 50  # 句子的最大长度: 所有句子统一成50个词, 不足不0, 超长阶段.
EMBED_DIM = 64  # 词向量维度: 词向量维度为64
HIDDEN_DIM = 64  # 隐藏层维度: 隐藏层维度为64
BATCH_SIZE = 64  # 批次大小: 批次大小为64
EPOCHS = 10  # 训练轮数: 训练轮数设置为10轮.
LR = 0.001  # 学习率: 0.001


# todo 1.定义函数: 加载数据
def load_data():
    # 1.数据加载和清洗
    df = pd.read_csv("./data/train.csv", sep=',', encoding='utf-8', header=0)
    print(df.columns)
    print(df.head())
    print(df.info())
    # 2.提取评论列, 转换为字符串类型 -> 转成Python列表
    texts = df['text'].astype(str).tolist()
    labels = df['label'].values
    return texts, labels


# todo 2.定义函数: 文本预处理
def text2seq(texts):
    # 1.文本分词
    tokens = [jieba.lcut(i) for i in texts]
    # 2.文本张量表示
    # 2.1统计每个词语的出现频率.
    word_count = {}
    for sentence in tokens:
        for word in sentence:
            word_count[word] = word_count.get(word, 0) + 1
    # 2.2 构件 词语 -> 数字 的映射表
    # 2.2.1 初始化词表, 0表示天重复, 1表示未知词.
    vocab = {'<PAD>': 0, '<UNK>': 1}
    # 2.2.2按词频从高到低排序, 取: 前10000 - 2 个高频词
    top_words = sorted(word_count, key=word_count.get, reverse=True)[:MAX_VOCAB_SIZE - 2]
    # 2.2.3遍历高频词, 依次加入词表, 并分配唯一编号.
    for word in top_words:
        vocab[word] = len(vocab)
    # 3文本特征处理
    # 3.1定义空列表存储最终序列
    seqs = []
    # 3.2遍历每条评论,并将词语转数字，并统一长度
    for sentence in tokens:
        seq = [vocab.get(word, 1) for word in sentence]
        seq = seq[:MAX_LEN] + [0] * (MAX_LEN - len(seq))
        seqs.append(seq)
    # 4. 返回数字序列和词表.
    return np.array(seqs), vocab


# todo 3.构建数据加载器: 自定义数据集类
class CommentDataset(Dataset):
    # todo 3.1 初始化函数: 传入序列和标签.
    def __init__(self, seqs, labels):
        # 1. 存储数字列表
        self.seqs = seqs
        # 2. 存储对应标签.
        self.labels = labels

    # todo 3.2 获取数据集总样本数量.
    def __len__(self):
        return len(self.seqs)

    # todo 3.3 根据索引获取单条数据(张量格式)
    def __getitem__(self, idx):
        # 返回 长整型序列张量 + 浮点型标签张量
        return torch.LongTensor(self.seqs[idx]), torch.FloatTensor([self.labels[idx]])


# todo 4.构建LSTM模型类:LSTM模型搭建
class LSTMModel(nn.Module):
    # todo 4.1初始化网络结构
    def __init__(self, vocab_size):
        # 1.初始化父类成员
        super().__init__()
        # 2.定义词嵌入层: 参1: 词表大小, 参2: 词嵌入维度, 参3: 填充索引.
        self.embed = nn.Embedding(vocab_size, EMBED_DIM, padding_idx=0)
        # 3.定义LSTM层:  参1: 输入维度, 参2: 隐藏层维度, 参3: 是否把批次放置到第一个维度
        self.lstm = nn.LSTM(EMBED_DIM, HIDDEN_DIM, batch_first=True)
        # 4.定义全连接层
        self.linear = nn.Linear(HIDDEN_DIM, 1)

    # todo 4.2前向传播
    def forward(self, x):
        # 1.词嵌入层
        x = self.embed(x)
        # 2.LSTM层
        out, (h, c) = self.lstm(x)
        # 3.全连接层
        out = self.linear(h[-1])
        return out


# todo 5.定义函数:模型训练
def train(model, loader, criterion, optimizer):
    # 1. 设置模型为训练模式.
    model.train()
    # 2. 定义变量, 记录: 本轮总损失.
    total_loss = 0
    # 3. 定义变量, 记录: 预测正确的样本个数.
    correct = 0
    # 4. 定义变量, 记录: 总样本数.
    total = 0
    # 5. 从数据加载器中获取每批次数据.
    for seq, label in loader:
        # 5.3梯度清零
        optimizer.zero_grad()
        # 5.1前向传播
        output = model(seq)
        # 5.2计算损失
        loss = criterion(output, label)
        # 5.4反向传播
        loss.backward()
        # 5.5参数更新
        optimizer.step()
        # 6. 统计训练指标.
        # 6.1 累加当前批次损失.
        total_loss += loss.item() * label.size(0)
        # 6.2 经过sigmoid > 0.5判为好评, 否则差评.
        pred = (torch.sigmoid(output) > 0.5).float()
        # 6.3统计预测正确的样本个数.
        correct += (pred == label).sum().item()
        # 6.4 统计总样本数.
        total += label.size(0)
    # 7. 返回(本轮的)平均损失 和 训练集准确率
    return total_loss / len(loader), correct / total


# todo 6.定义函数：模型评估
def evaluate(model, loader):
    # 1.设置模型为评估模式
    model.eval()
    predicts = []
    trues = []
    # 2. 评估阶段 不计算梯度, 节省显存.
    with ((((torch.no_grad())))):
        # 遍历测试集中的数据
        for seq, label in loader:
            predict = model(seq)
            predict = (torch.sigmoid(predict) > 0.5).float()
            predicts.extend(predict)
            trues.extend(label.tolist())
        return accuracy_score(trues, predicts), precision_score(trues, predicts, zero_division=0), recall_score(trues,
                                                                                                                predicts,
                                                                                                                zero_division=0), f1_score(
            trues, predicts, zero_division=0)


# todo 7.定义函数：单条评论预测函数
def predict(model, text, vocab):
    model.eval()
    # 1.文本分词
    token = jieba.lcut(text)
    # 2.文本张量表示
    seq = [vocab.get(word, 1) for word in token]
    # 3.文本特征处理
    seq = torch.tensor(seq[:MAX_LEN] + [0] * (MAX_LEN - len(seq)))
    # 4.模型预测
    with torch.no_grad():
        output = model(seq)
    return "好评" if torch.sigmoid(output).item() > 0.5 else "差评"


if __name__ == '__main__':
    # 1. 加载数据
    texts, labels = load_data()
    # 2.文本预处理
    seqs, vocab = text2seq(texts)
    print(f'seqs 酒店评论转数字列表: {seqs}, {seqs.shape}')
    # 3.划分训练集和测试集
    train_seq, test_seq, train_label, test_lable = train_test_split(seqs, labels, test_size=0.2, random_state=42)
    # 4. 构建数据加载器
    train_dataloader = DataLoader(CommentDataset(train_seq, train_label), batch_size=BATCH_SIZE,
                                  shuffle=True)  # 训练集打乱顺序
    test_dataloader = DataLoader(CommentDataset(test_seq, test_lable), batch_size=BATCH_SIZE, shuffle=false)  # 测试集不打乱顺序
    # 5.初始化模型, 损失函数, 优化器.
    model = LSTMModel(len(vocab))
    criterion = nn.BCEWithLogitsLoss()
    optimizer = torch.optim.Adam(model.parameters(), lr=LR)
    # 6.模型训练
    print('\n 开始训练...')
    for epoch in range(EPOCHS):
        train_loss, train_acc = train(model, train_dataloader, criterion, optimizer)
        print(f"第{epoch}轮的平均损失:{train_loss} 和 训练集准确率:{train_acc}")
    # 7.模型评估
    test_acc, test_precision, test_recall, test_f1 = evaluate(model, test_dataloader)
    print(
        f"测试集准确率：{test_acc}、精确率 (Precision)：{test_precision}、召回率 (Recall)：{test_recall}、F1分数 (F1-Score):{test_f1}")
    #8.单条评论测试
    text = '环境差, 隔音不好, 非常不满意'
    print(f"评论：{text} 模型预测结果:{predict(model, text, vocab)}")
