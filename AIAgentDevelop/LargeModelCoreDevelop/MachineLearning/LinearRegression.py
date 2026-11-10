"""
线性回归：利用 回归方程(函数) 对 一个或多个自变量(特征值)和因变量(目标值)之间 关系进行建模的一种分析方式

【实操】波士顿房价预测

"""


# 导包
import pandas as pd
import numpy as np
# from sklearn.datasets import load_boston
from sklearn.linear_model import LinearRegression, SGDRegressor
from sklearn.metrics import mean_squared_error
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import StandardScaler

# 1.数据清洗与预处理
# boston = load_boston() 1.2.0以下版本实现
data_url = "http://lib.stat.cmu.edu/datasets/boston"
raw_df = pd.read_csv(data_url, sep=r"\s+", skiprows=22, header=None)
data = np.hstack([raw_df.values[::2, :], raw_df.values[1::2, :2]])
target = raw_df.values[1::2, 2]
boston = pd.DataFrame(data, columns=['CRIM', 'ZN', 'INDUS', 'CHAS', 'NOX', 'RM', 'AGE', 'DIS', 'RAD', 'TAX', 'PTRATIO', 'B', 'LSTAT'])
print(f"数据:{boston.head(5)}")
print(f"信息：{boston.info()}")
print(f"描述：{boston.describe()}")
#2.数据集划分
"""
输入参数
boston.data    # 特征矩阵 X，形状 (506, 13)
boston.target  # 目标值 y，形状 (506,)
test_size      测试集占总数据的 20%，训练集占 80%
random_state   随机种子，固定后每次运行划分结果都一样，保证可复现  

返回值
x_train：训练集特征，
x_test：测试集特征
y_train：训练集目标值
y_test：测试集目标值
"""
x_train,x_test,y_train,y_test = train_test_split(data, target, test_size=0.2, random_state=10)

#3.特征工程（特征预处理-标准化）
process = StandardScaler()
x_train = process.fit_transform(x_train)
x_test= process.transform(x_test)

#4.模型训练
# 4.1 实例化(正规方程)
"""
sklearn.linear_model.LinearRegression(fit_intercept=True)

通过正规方程优化
参数：fit_intercept，是否计算偏置
属性：LinearRegression.coef_ （回归系数） LinearRegression.intercept_（偏置）
通过梯度下降优化
sklearn.linear_model.SGDRegressor(loss="squared_loss", fit_intercept=True, learning_rate ='constant', eta0=0.01)

参数：loss（损失函数类型），fit_intercept（是否计算偏置）learning_rate （学习率）
属性：SGDRegressor.coef_ （回归系数）SGDRegressor.intercept_ （偏置）
"""
# model = LinearRegression(fit_intercept=True)
model = SGDRegressor(learning_rate='constant',eta0=0.01)
model.fit(x_train, y_train)
# 4.2 训练模型
model.fit(x_train, y_train)
print(f"回归系数:{model.coef_}")
print(f"偏置:{model.intercept_}")
# 5.模型预测
y_predict = model.predict(x_test)
# 6.模型评估
"""
Mean Absolute Error (MAE):平均绝对误差       ---MAE 越小模型预测约准确 mean_absolute_error(y_test,y_predict)
Mean Squared Error (MSE):均方误差           ---MSE 越小模型预测约准确 mean_squared_error(y_test,y_predict)
Root Mean Squared Error (RMSE):均方根误差   ---RMSE 越小模型预测约准确

"""
print(f"MSE:{mean_squared_error(y_test,y_predict)}")








