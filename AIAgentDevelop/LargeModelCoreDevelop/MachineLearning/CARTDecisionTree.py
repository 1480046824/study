"""
Cart树:Cart模型是一种决策树模型，它即可以用于分类，也可以用于回归。分类和回归树模型采用不同的最优化策略。Cart回归树使用平方误差最小化策略，Cart分类生成树采用的基尼指数最小化策略。

决策树的建立过程：

1.特征选择：选取有较强分类能力的特征。

2.决策树生成：根据选择的特征生成决策树。

3.决策树也易过拟合，采用剪枝的方法缓解过拟合。

【实践】泰坦尼克号生存案例
"""
import pandas as pd
from matplotlib import pyplot as plt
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
#3.1超参数调优
estimator = DecisionTreeClassifier()
param_grid = {"criterion": ["gini", "entropy"],"min_samples_leaf":range(1,11),"min_samples_split":range(2,11)}
params = GridSearchCV(estimator=estimator, param_grid=param_grid, cv=5).fit(x_train, y_train).best_params_
print(f"超参数：{params}")
#  criterion: 选择最优特征标准: 默认gini,可以是熵"entropy";  max_depth: 树的最大深度
estimator = DecisionTreeClassifier(criterion=params["criterion"], max_depth=10, min_samples_leaf= params["min_samples_leaf"],min_samples_split= params["min_samples_split"],random_state=0)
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
#绘图展示分裂树
plt.figure(figsize=(50, 80))
plot_tree(estimator,
          filled=True, # 填充颜色
          max_depth=10, # 显示的树深度
          feature_names=X.columns,
          class_names=["Died", "Survived"],
          )
plt.show()


