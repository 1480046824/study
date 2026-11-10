"""
随机森林:随机森林是基于 Bagging 思想实现的一种集成学习算法，它采用决策树模型作为每一个基学习器。
构造过程：
    训练：
    有放回的产生训练样本
    随机挑选 n 个特征（n 小于总特征数量）
    预测：平权投票，多数表决输出预测结果
集成学习算法一般分为：bagging和boosting
    Baggging 框架通过有放回的抽样产生不同的训练集，从而训练具有差异性的弱学习器，然后通过平权投票、多数表决的方式决定预测结果。
    Boosting 体现了提升思想，每一个训练器重点关注前一个训练器不足的地方进行训练，通过加权投票的方式，得出预测结果。

    【实践】 随机森林泰坦尼克号生存预测
"""

import pandas as pd
from matplotlib import pyplot as plt
from sklearn.ensemble import RandomForestClassifier
from sklearn.metrics import precision_score, recall_score, f1_score, classification_report
from sklearn.model_selection import train_test_split, GridSearchCV
from sklearn.tree import DecisionTreeClassifier, plot_tree

# 1.数据清洗和预处理
train_data = pd.read_csv('./train.csv', )
print(f"数据：{train_data.head()}")
print(f"信息：{train_data.info()}")
# 特征选择
X = train_data[["Pclass", "Sex", "Age"]]
Y = train_data["Survived"]
# 缺失值填充
X = X.copy()  # 避免改变原数据
X = X.fillna(X["Age"].mean())
#字符特征转数值 --> get_dummies [独热编码<->one-hot编码]
X = pd.get_dummies(X, columns=["Sex"],drop_first=True)
# 数据集划分
x_train, x_test, y_train, y_test = train_test_split(X, Y, test_size=0.2, random_state=0)
#2.特征工程：因为树类模型是对特征点进行分裂, 数值的大小对分裂结果没有影响, 所以树模型不用做归一化 / 标准化
#3.模型训练
"""
随机森林 API
    sklearn.ensemble.RandomForestClassifier()

    n_estimators：决策树数量，(default = 10)

    Criterion：entropy、或者 gini, (default = gini)

    max_depth：指定树的最大深度，(default = None 表示树会尽可能的生长)

    max_features="auto”, 决策树构建时使用的最大特征数量

    If "auto", then max_features=sqrt(n_features).
    If "sqrt", then max_features=sqrt(n_features)(same as "auto").
    If "log2", then max_features=log2(n_features).
    If None, then max_features=n_features.
    bootstrap：是否采用有放回抽样，如果为 False 将会使用全部训练样本，(default = True)

    min_samples_split： 结点分裂所需最小样本数，(default = 2)

    如果节点样本数少于min_samples_split，则不会再进行划分.
    如果样本量不大，不需要设置这个值.
    如果样本量数量级非常大，则推荐增大这个值.
    min_samples_leaf： 叶子节点的最小样本数，(default = 1)

    如果某叶子节点数目小于样本数，则会和兄弟节点一起被剪枝.
    较小的叶子结点样本数量使模型更容易捕捉训练数据中的噪声.
    min_impurity_split: 节点划分最小不纯度

    如果某节点的不纯度(基尼系数，均方差)小于这个阈值，则该节点不再生成子节点，并变为叶子节点.
    一般不推荐改动默认值1e-7。

"""
#3.1超参数调优
estimator = RandomForestClassifier()
param_grid = {"n_estimators":[5,10,15],"criterion": ["gini", "entropy"],"min_samples_leaf":range(1,11),"min_samples_split":range(2,11)}
params = GridSearchCV(estimator=estimator, param_grid=param_grid, cv=5).fit(x_train, y_train).best_params_
print(f"超参数：{params}")
#  criterion: 选择最优特征标准: 默认gini,可以是熵"entropy";  max_depth: 树的最大深度
estimator = RandomForestClassifier(n_estimators = params["n_estimators"],criterion=params["criterion"], max_depth=10, min_samples_leaf= params["min_samples_leaf"],min_samples_split= params["min_samples_split"],random_state=0)
estimator.fit(x_train, y_train)
# 4. 模型预测
y_pre = estimator.predict(x_test)
#5.模型评估
print(f"准确率:{estimator.score(x_test,y_test)}")
print("Precision:", precision_score(y_test, y_pre))
print("Recall:   ", recall_score(y_test, y_pre))
print("F1:       ", f1_score(y_test, y_pre))
print("特征重要性: ", estimator.feature_importances_)
print("分类评估报告:", classification_report(y_test, y_pre, target_names=["未幸存", "已幸存"]))
