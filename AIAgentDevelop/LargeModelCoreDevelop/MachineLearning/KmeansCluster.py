"""
聚类算法: 一种典型的无监督学习算法，主要用于将相似的样本自动归到一个类别中。

根据实现方法分类
    - K-means：按照质心分类，主要介绍K-means，通用、普遍
    - 层次聚类：对数据进行逐层划分，直到达到聚类的类别个数
    - DBSCAN聚类是一种基于密度的聚类算法
    - 谱聚类是一种基于图论的聚类算法

评估指标：
    SSE-误差平方和：所有样本点到其所属簇中心的距离平方之和; SSE 越小，表示数据点越接近它们的中心，聚类效果越好
    SC-轮廓系数: 衡量每个样本与本簇内其他样本的相似度（凝聚度）和与最近邻簇样本的相似度（分离度）的综合指标
        取值范围：[-1, 1]
            取值	含义
            接近 1	簇内紧凑、簇间分离，聚类效果好
            接近 0	簇间边界模糊，样本在边界附近
            接近 -1	样本可能被分到了错误的簇，聚类效果差
    CH-方差比准则: 用簇间离散度与簇内离散度的比值来衡量聚类效果; CH 越大越好：说明簇间越分散、簇内越紧凑

【实践】对顾客进行聚类
"""
import pandas as pd
from matplotlib import pyplot as plt
from sklearn.cluster import KMeans
from sklearn.preprocessing import StandardScaler

# 1.数据清洗与预处理
customer_data = pd.read_csv("./customers.csv")
print(f"数据：{customer_data.head()}")
print(f"信息：{customer_data.info()}")
# 对 Gender 特征进行独热编码
customer_data = pd.get_dummies(customer_data, columns=["Gender"], drop_first=True)
# 2.特征工程
# 特征选择
customer_data = customer_data.iloc[:, 1:]
# 特征预处理-标准化
process = StandardScaler()
customer_data_train = process.fit_transform(customer_data)
# 3.模型训练
"""
聚类API:

sklearn.cluster.KMeans(n_clusters=8)
参数:
n_clusters:开始的聚类中心数量
整型，缺省值=8，生成的聚类数，即产生的质心（centroids）数。
方法:
estimator.fit(x)
estimator.predict(x)
estimator.fit_predict(x)
计算聚类中心并预测每个样本属于哪个类别,相当于先调用fit(x),然后再调用predict(x)
"""
# 肘部法寻找质心个数
sse = []
for i in range(1, 20):
    estimator = KMeans(n_clusters=i, random_state=0)
    estimator.fit(customer_data_train)
    sse.append(estimator.inertia_)
print(sse[:])
plt.plot(range(1, 20), sse)
plt.show()
# 4.模型预测:通过肘方法判断出最佳质心的个数
model = KMeans(n_clusters=5, random_state=0).fit(customer_data_train)
y_pred = model.fit_predict(customer_data_train)
# 7. 聚类结果可视化
plt.scatter(customer_data.iloc[:,1],customer_data.iloc[:,2],c=y_pred,cmap='viridis', s=60, alpha=0.7, edgecolors='k')
plt.title('Clusters of customers')
plt.xlabel('Annual Income (k$)')
plt.ylabel('Spending Score (1-100)')
plt.legend()
plt.show()
