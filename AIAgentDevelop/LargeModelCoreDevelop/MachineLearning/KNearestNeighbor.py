"""
K-近邻算法(K Nearest Neighbor):如果一个样本在特征空间中的 k 个最相似的样本中的大多数属于某一个类别，则该样本也属于这个类别

解决问题：分类问题、回归问题
算法思想：若一个样本在特征空间中的 k 个最相似的样本大多数属于某一个类别，则该样本也属于这个类别
相似性：欧氏距离

【实操】利用KNN算法进行鸢尾花分类
"""
import numpy as np
import matplotlib.pyplot as plt
import pandas as pd
import seaborn as sns
from sklearn.datasets import load_iris
from sklearn.metrics import accuracy_score, precision_score, recall_score, f1_score
from sklearn.model_selection import train_test_split, GridSearchCV
from sklearn.neighbors import KNeighborsClassifier
from sklearn.preprocessing import StandardScaler

#1.数据清洗与预处理
iris_data = load_iris()
print(f"数据集: {iris_data.data[0:5]}")
print(f"数据集的描述信息:{iris_data.DESCR}")
#数据展示
iris_df = pd.DataFrame(iris_data.data, columns=iris_data.feature_names)
print(iris_df.head())
iris_df['label'] = iris_data.target
# 可视化, x=花瓣长度, y=花瓣宽度, data=iris的df对象, hue=颜色区分, fit_reg=False 不绘制拟合回归线.
sns.lmplot(iris_df,x='petal length (cm)', y='petal width (cm)',hue='label', fit_reg=False)
plt.title('iris data')
plt.show()

#2.数据集划分
x_train,x_test,y_train,y_test = train_test_split(iris_data.data, iris_data.target, test_size=0.2, random_state=42)
#3.特征工程（特征预处理-标准化）
process = StandardScaler()
x_train = process.fit_transform(x_train)
x_test = process.transform(x_test)
#4.模型训练-(超参数调优）
#4.1超参数调优(交叉验证&网格搜索)
"""
交叉验证
先把整个数据集随机分成 K 份，每一份大小差不多，而且互相不重叠;然后做 K 轮训练,最后把 K 轮的评估结果取平均，作为模型性能;
    交叉验证法原理：将数据集划分为 cv=10 份    
    1.第一次：把第一份数据做验证集，其他数据做训练   
    2.第二次：把第二份数据做验证集，其他数据做训练 
    3.... 以此类推，总共训练10次，评估10次。 
    4.使用训练集+验证集多次评估模型，取平均值做交叉验证为模型得分 
    5.若k=5模型得分最好，再使用全部训练集(训练集+验证集) 对k=5模型再训练一边，再使用测试集对k=5模型做评估
网格搜索
网格搜索是模型调参的有力工具。寻找最优超参数的工具！
    只需要将若干参数传递给网格搜索对象，它自动帮我们完成不同超参数的组合、模型训练、模型评估，最终返回一组最优的超参数。

网格搜索 + 交叉验证的强力组合 (模型选择和调优)
    交叉验证解决模型的数据输入问题(数据集划分)得到更可靠的模型
    网格搜索解决超参数的组合
    两个组合再一起形成一个模型参数调优的解决方案
交叉验证网格搜索的API:
    sklearn.model_selection.GridSearchCV(estimator, param_grid=None, cv=None)
        对估计器的指定参数值进行详尽搜索
        estimator：估计器对象
        param_grid：估计器参数(dict){"n_neighbors":[1,3,5]}
        cv：指定几折交叉验证
        fit：输入训练数据
        score：准确率
        结果分析：
            bestscore_：在交叉验证中验证的最好结果
            bestestimator：最好的参数模型
            cvresults：每次交叉验证后的验证集准确率结果和训练集准确率结果
"""
#4.1.1 创建估计器对象.
estimator = KNeighborsClassifier()
# 4.1.2 使用校验验证网格搜索.  指定参数范围.
param_grid = {"n_neighbors": range(1, 10)}
# 4.1.3 具体的 网格搜索过程 + 交叉验证.
estimator = GridSearchCV(estimator=estimator,param_grid=param_grid,cv=5)
estimator.fit(x_train, y_train)
# 4.1.4 交叉验证, 网格搜索结果查看.
print(f"网格搜索平均测试得分:{estimator.best_score_}")       # 模型在交叉验证中, 所有参数组合中的最高平均测试得分
print(f"网格搜索最优的估计器对象:{estimator.best_estimator_}")   # 最优的估计器对象.
print(f"模型在交叉验证中的结果:{estimator.cv_results_}")       # 模型在交叉验证中的结果.
print(f"模型在交叉验证中的结果:{estimator.best_params_}")      # 模型在交叉验证中的结果.
#4.2 得到最优模型后, 对模型重新预测.
estimator =KNeighborsClassifier(n_neighbors=3)
estimator.fit(x_train,y_train)

#5.模型预测
y_pre = estimator.predict(x_test)
print(f"测试集预估结果: \n sepal-length sepal-width  petal-length petal-width class class_pre \n{np.column_stack([x_test, y_test, y_pre])}")
#6.模型评估
"""
混淆矩阵：
	     预测为正	     预测为负
实际为正	TP（真正例）	FN（假负例）
实际为负	FP（假正例）	TN（真负例）

1. 准确率（Accuracy）：预测正确的样本占总样本的比例。
Accuracy = (TP + TN) / (TP + TN + FP + FN)
2. 精确率（Precision）：预测为正的样本中，真正为正的比例。
Precision = TP / (TP + FP)
3.召回率（Recall）：实际为正的样本中，被正确预测为正的比例。
Recall = TP / (TP + FN)
4. F1 分数（F1-Score）：精确率和召回率的调和平均。
F1 = 2 × (Precision × Recall) / (Precision + Recall)
类别均衡:
Accuracy、ROC-AUC
类别不平衡:
F1、PR-AUC、MCC、Balanced Accuracy
"""
#模型预估, 方式1: 直接计算准确率,
my_score = estimator.score(x_test,y_test)
print(f"准确率(方式1):{my_score}")
#模型预估, 方式2: 直接计算准确率,
my_score2 = accuracy_score(y_test,y_pre)
print(f"准确率(方式2):{my_score2}")





