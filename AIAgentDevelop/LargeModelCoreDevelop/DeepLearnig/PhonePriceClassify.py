"""
深度学习建模流程
    获取数据源
    数据预处理
        构建数据集对象DataSet
        转成数据加载器DataLoader(DataSet, batch_size=16, shuffle=True)
    搭建神经网络
    实例化神经网络对象
        225原则进行模型训练
        2: 实例化损失函数(criterion)，优化器(optimizer)
        2: 写两层循环，外层是epoch轮次，内层遍历dataloader
        5: 内层循环中的五个步骤
            前向传播得到预测值
            计算损失
            梯度清零optimizer.zero_grad()
            反向传播criterion.backward()
            参数更新optimizer.step()
【案例】手机价格分类案例
"""
import datetime
import time

import numpy as np
import pandas as pd
import torch
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import StandardScaler
from torch.utils.data import TensorDataset, DataLoader


# 构建数据集
def create_dataset():
    # 使用pandas读取数据
    data = pd.read_csv("./手机价格预测.csv")
    print(f"数据信息：{data.info()}")
    # 特征选择
    x, y = data.iloc[:, :-1], data.iloc[:, -1].values
    # 特征预处理-标准化
    x = StandardScaler().fit_transform(x)
    # 数据集划分
    x_train, x_valid, y_train, y_valid = train_test_split(x, y, test_size=0.2, random_state=42)
    # 构建数据集对象DataSet
    train_dataset = TensorDataset(torch.tensor(x_train,dtype= torch.float32), torch.tensor(y_train))
    valid_dataset = TensorDataset(torch.tensor(x_valid,dtype=torch.float32), torch.tensor(y_valid))
    return train_dataset, valid_dataset, x_train.shape[1], len(np.unique(y))


# 构建分类神经网络模型
class PhonePriceClassifyModel(torch.nn.Module):
    def __init__(self, input_dim, output_dim):
        # 继承父类的构造方法
        super(PhonePriceClassifyModel, self).__init__()
        # 第一层隐藏层
        self.linear1 = torch.nn.Linear(in_features=input_dim, out_features=128, bias=True)
        # 参数初始化
        torch.nn.init.kaiming_normal_(self.linear1.weight, nonlinearity='relu')
        torch.nn.init.ones_(self.linear1.bias)
        # 第二层隐藏层
        self.linear2 = torch.nn.Linear(in_features=128, out_features=256, bias=True)
        # 参数初始化
        torch.nn.init.kaiming_normal_(self.linear2.weight, nonlinearity='relu')
        torch.nn.init.ones_(self.linear2.bias)
        # 输出层
        self.output = torch.nn.Linear(in_features=256, out_features=output_dim, bias=True)

    def forward(self, x):
        # 第一层隐藏层计算
        x = torch.relu(self.linear1(x))
        # 第二层隐藏层计算
        x = torch.relu(self.linear2(x))
        # 输出层计算:使用softmax激活计算，后续创建损失函数时CrossEntropyLoss=softmax+损失计算
        return self.output(x)


# 模型训练
def model_train(train_dataset, input_dim, output_dim):
    # 初始化模型
    model = PhonePriceClassifyModel(input_dim, output_dim)
    # 构建DataLoader
    data_loader = DataLoader(train_dataset, batch_size=16, shuffle=True)
    # 损失函数
    criterion = torch.nn.CrossEntropyLoss()
    # 优化器
    optimizer = torch.optim.Adam(model.parameters(), lr=1e-3, betas=(0.9, 0.999), eps=1e-08)
    # 梯度递减迭代
    for epoch_idx in range(200):
        # 统计平均损失和训练时间
        start = time.time()
        total_loss = 0.0
        total_num = 0
        # 遍历每个batch数据进行处理
        for x, y in data_loader:
            # 前向传播得到预测值
            model.train()
            output = model(x)
            # 计算损失
            loss = criterion(output, y)
            # 梯度清零
            optimizer.zero_grad()
            # 反向传播
            loss.backward()
            # 更新参数
            optimizer.step()
            total_loss += loss.item() * len(y)
            total_num += len(y)
            print(f"epoch: {epoch_idx + 1} loss: {total_loss / total_num}, time: {time.time() - start}")
    # 模型保存
    torch.save(model.state_dict(), './model/phone-price-model2.pth')

# 模型评估
def model_evaluate(valid_dataset, input_dim, output_dim):
    # 加载模型和训练好的网络参数
    model = PhonePriceClassifyModel(input_dim, output_dim)
    # load_state_dict:将加载的参数字典应用到模型上
    # load:加载用来保存模型参数的文件
    model.load_state_dict(torch.load('./model/phone-price-model2.pth'))
    # 构建加载器
    dataloader = DataLoader(valid_dataset, batch_size=16)
    #遍历测试集中的数据
    correct = 0.0
    for x, y in dataloader:
        model.eval()  # 使用推理模式
        # argmax: 最大值对应的下标, 即类别编码
        y_pred = torch.argmax(model(x), dim=1)
        # 获取预测正确的个数
        correct += (y_pred == y).sum()
    # 求预测精度
    print('Acc: %.5f' % (correct.item() / len(valid_dataset)))

if __name__ == '__main__':
    train_dataset, valid_dataset, input_dim, output_dim = create_dataset()
    model_train(train_dataset, input_dim, output_dim)
    model_evaluate(valid_dataset, input_dim, output_dim)
