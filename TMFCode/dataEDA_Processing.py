"""
投满分文本多分类: 数据分析和预处理类

主要为对实际对数据，例如train.txt、test.tx或者相关数据文件的分析代码实现。前面我们整体已经知道train.txt主要为两列，一列是文本，一列是标签。我们可以分析以下指标：

训练等相关数据数据量

train.txt的类别样本是否均衡，类别占比情况

样本的文本大概是怎样的
"""
from collections import Counter

import jieba
import seaborn as sns
from matplotlib import pyplot as plt

import config as Config
import pandas as pd

# todo 0.初始化配置类
cfg = Config.Config()

# todo 1.文本预处理：数据分析
# 1.统计标签分布
df_train = pd.read_csv(cfg.train_datapath, sep="\t", names=["text", "label"])
df_test = pd.read_csv(cfg.test_datapath, sep="\t", names=["text", "label"])
df_dev = pd.read_csv(cfg.dev_datapath, sep="\t", names=["text", "label"])
print(f"训练数据前5行数据：{df_train.head()}")
print(f"训练数据信息：{df_train.info()}")
print(f"训练数据描述：{df_train.describe()}")
# 2.统计标签分布及占比
print("\n标签分布：")
for label, count in Counter(df_train["label"]).items():
    print(f"标签 {label}：{count} 次，标签占比{(count / len(df_train)) * 100:.2f}%")
# 画图展示
# data表示数据来源 x=‘label’表示按照这个字段进行分组
sns.countplot(x='label', data=df_train)
plt.title("train_data_label_count")
plt.show()
# 3. 分析文本长度
df_train["text_len"] = list(map(lambda x: len(x),df_train["text"]))
print(f"文本长度前5行:\n {df_train["text_len"].head()}")
#柱状分布画图
# df_train["text_len"].value_counts().sort_index().plot(kind='bar')
sns.countplot(x='text_len', data=df_train)
plt.title("train_data_text_len_columnar")
plt.xticks([])
plt.show()
#散点分布图
plt.title("train_data_text_len_scatter")
sns.stripplot(y="text_len", x="label", data=df_train)
plt.show()

#todo 2.文本预处理：文本分词
df_train['word'] = df_train['text'].apply(lambda x:" ".join(jieba.lcut(x)[:30]))
df_test['word'] = df_test['text'].apply(lambda x:" ".join(jieba.lcut(x)[:30]))
df_dev['word'] = df_dev['text'].apply(lambda x:" ".join(jieba.lcut(x)[:30]))

#todo 3.保存数据
#index=False: 在保存文件时，不把 DataFrame 的行索引（行号）写入文件
df_train[["text", "label",'word']].to_csv(cfg.process_train_datapath,index=False)
print(f"train数据已经处理完成，已经成功保存至：{cfg.process_train_datapath}")
df_test.to_csv(cfg.process_test_datapath)
print(f"test数据已经处理完成，已经成功保存至：{cfg.process_test_datapath}")
df_dev.to_csv(cfg.process_dev_datapath)
print(f"dev数据已经处理完成，已经成功保存至：{cfg.process_dev_datapath}")



