"""
投满分文本多分类: 数据分析和预处理类

主要为对实际对数据，例如train.txt、test.tx或者相关数据文件的分析代码实现。前面我们整体已经知道train.txt主要为两列，一列是文本，一列是标签。我们可以分析以下指标：

训练等相关数据数据量

train.txt的类别样本是否均衡，类别占比情况

样本的文本大概是怎样的
"""
import os
from collections import Counter

import jieba
import seaborn as sns
from matplotlib import pyplot as plt

from config import *
import utils
import pandas as pd

# todo 0.初始化配置类
cfg = Config()

# todo 1.文本预处理：数据分析
# 步骤 0：检查文件存在性
utils.check_files(cfg.class_datapath, cfg.train_datapath, cfg.dev_datapath, cfg.test_datapath, cfg.final_data)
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
df_train["text_len"] = list(map(lambda x: len(x), df_train["text"]))
print(f"文本长度前5行:\n {df_train["text_len"].head()}")
# 柱状分布画图
# df_train["text_len"].value_counts().sort_index().plot(kind='bar')
sns.countplot(x='text_len', data=df_train)
plt.title("train_data_text_len_columnar")
plt.xticks([])
plt.show()
# 散点分布图
plt.title("train_data_text_len_scatter")
sns.stripplot(y="text_len", x="label", data=df_train)
plt.show()

# todo 2.文本预处理：文本分词
# 词级别
df_train['word'] = df_train['text'].apply(lambda x: " ".join(jieba.lcut(x)[:30]))
df_test['word'] = df_test['text'].apply(lambda x: " ".join(jieba.lcut(x)[:30]))
df_dev['word'] = df_dev['text'].apply(lambda x: " ".join(jieba.lcut(x)[:30]))
# 字符级别
df_train['char'] = df_train['text'].apply(lambda x: " ".join(str(x).strip()[:30]))
df_test['char'] = df_test['text'].apply(lambda x: " ".join(str(x).strip()[:30]))
df_dev['char'] = df_dev['text'].apply(lambda x: " ".join(str(x).strip()[:30]))


# todo 3.基线模型(随机森林)数据预处理保存
def save_data_basic():
    # index=False: 在保存文件时，不把 DataFrame 的行索引（行号）写入文件
    df_train[["text", "label", 'word']].to_csv(cfg.process_train_datapath, index=False)
    print(f"train数据已经处理完成，已经成功保存至：{cfg.process_train_datapath}")
    df_test.to_csv(cfg.process_test_datapath)
    print(f"test数据已经处理完成，已经成功保存至：{cfg.process_test_datapath}")
    df_dev.to_csv(cfg.process_dev_datapath)
    print(f"dev数据已经处理完成，已经成功保存至：{cfg.process_dev_datapath}")


# todo 4.fasttext模型数据预处理保存
def save_data_fasttext():
    # 定义预处理文件保存路径
    train_word_datapath = cfg.final_data + r"./process_train_fasttext_word.txt"
    test_word_datapath = cfg.final_data + r"./process_test_fasttext_word.txt"
    dev_word_datapath = cfg.final_data + r"./process_dev_fasttext_word.txt"
    train_char_datapath = cfg.final_data + r"./process_train_fasttext_char.txt"
    test_char_datapath = cfg.final_data + r"./process_test_fasttext_char.txt"
    dev_char_datapath = cfg.final_data + r"./process_dev_fasttext_char.txt"
    # 读取类别文件，生成 ID 到类别名的映射
    """
    enumerate():在遍历一个可迭代对象（如文件、列表）时，同时获取当前元素的“索引（下标）”和“值” 返回值:(索引, 元素值)
    """
    id2name = {}
    with open(cfg.class_datapath, "r", encoding="utf-8") as f:
        for idx, line in enumerate(f):
            id2name[idx] = line.strip()
    print("类别映射:", id2name)
    # fastText训练数据构造
    fasttext_data_structure(train_word_datapath, train_char_datapath, id2name,df_train)
    fasttext_data_structure(test_word_datapath, test_char_datapath, id2name,df_test)
    fasttext_data_structure(dev_word_datapath, dev_char_datapath, id2name,df_dev)


# fastText训练数据构造
def fasttext_data_structure(word_datapath, char_datapath, id2name,data_frame):
    """
    根据传入的 DataFrame 数据，生成 FastText 所需的特定格式文件。

    该函数会遍历 `data_frame` 的每一行，提取标签 ID、词级别分词（word）和字符级别分词（char），
    并将它们拼接成 FastText 要求的 "__label__类别名 文本内容" 格式，
    最后分别写入到指定的词级别文件和字符级别文件中。

    Args:
        word_datapath (str): 词级别（word）训练数据文件的保存路径。
        char_datapath (str): 字符级别（char）训练数据文件的保存路径。
        id2name (dict): 标签 ID 到类别名称的映射字典。格式如 {0: 'finance', 1: 'realty', ...}。
        data_frame (pd.DataFrame): 包含 'label'、'word' 和 'char' 三列的 Pandas 数据表。

    Returns:
        None: 该函数不返回任何数据，仅用于生成并写入文件。

    Raises:
        KeyError: 如果 data_frame 中的 label 字段的值无法在 id2name 字典中找到对应键。
        FileNotFoundError: 如果传入的文件路径中的目录不存在。
        AttributeError: 如果 data_frame 不是有效的 Pandas DataFrame 或缺失所需列。

    Note:
        - 采用 'w'（写入）模式打开文件，如果目标文件已存在，原有的内容将被**覆盖清空**。
        - 使用单层 `with` 语句包裹循环，极大地减少了磁盘 I/O 次数，性能优异。
        - 为了防止中文乱码，文件强制使用了 'utf-8' 编码。

    Examples:
        >>> import pandas as pd
        >>> df = pd.DataFrame({'label': [0], 'word': ['你 好'], 'char': ['你 好']})
        >>> id2name = {0: 'greeting'}
        >>> fasttext_data_structure('./word.txt', './char.txt', id2name, df)
        # 文件 word.txt 和 char.txt 中均会生成：__label__greeting 你 好
    """
    with open(word_datapath, 'w', encoding="utf-8") as word_file, open(char_datapath, 'w',
                                                             encoding="utf-8") as char_file:
        for idx, row in data_frame.iterrows():
            char_file.write(f"__label__{id2name[row['label']]} {row['char']}\n")
            word_file.write(f"__label__{id2name[row['label']]} {row['word']}\n")


if __name__ == '__main__':
    # 基线模型(随机森林)数据预处理保存
    # save_data_basic()
    # fasttext模型数据预处理保存
    save_data_fasttext()
