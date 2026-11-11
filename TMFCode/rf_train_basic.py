"""
用于实现 集成学习 -> 随机森林模型的训练 和 保存模型的动作.
"""
import os
import pickle

import pandas as pd
from sklearn.ensemble import RandomForestClassifier
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics import precision_score, recall_score, f1_score
from sklearn.model_selection import train_test_split
from tqdm import tqdm

from config import Config

# todo 0.加载配置文件
cfg = Config()
# 读取停用词
stop_words = open(cfg.stop_words_path, 'r', encoding='utf-8').read().split()
# todo 1.文本预处理：文本张量表示
# 加载文本分词
x_train = pd.read_csv(cfg.process_train_datapath, encoding='utf-8')['word']
y_train = pd.read_csv(cfg.process_train_datapath, encoding='utf-8')["label"]
x_test = pd.read_csv(cfg.process_test_datapath, encoding='utf-8')['word']
y_test = pd.read_csv(cfg.process_test_datapath, encoding='utf-8')["label"]
# 将文本转换为数值特征:TF-IDF向量化
tfidf = TfidfVectorizer(stop_words=stop_words)
features_train = tfidf.fit_transform(x_train)
features_test = tfidf.transform(x_test)
print(f"向量化器: \n {features_train}")
# print(features.shape)
# print(list(tfidf.get_feature_names_out()))
# print(len(tfidf.get_feature_names_out()))
# print(tfidf.vocabulary_)
# print(len(tfidf.vocabulary_))
# todo 2.模型训练
# 数据集划分
model = RandomForestClassifier(random_state=0, n_jobs=-1, )
# 使用 tqdm 包装 model.fit 来显示进度条
for _ in tqdm(range(1), desc="RandomForest模型训练进度...."):
    model.fit(features_train, y_train)
# todo 3.模型预测
y_pred = model.predict(features_test)
# todo 4.模型评估
"""
准确率: 0.8264166666666667
精确率:  0.8309207201034978
召回率： 0.8261506205596492
F1分数： 0.8272051177590232
"""
print(f"准确率: {model.score(features_test, y_test):.2f}%")
print(f"精确率: {precision_score(y_test, y_pred, average='macro'):.2f}")
print(f"召回率：{recall_score(y_test, y_pred, average='macro'):.2f}")
print(f"F1分数：{f1_score(y_test, y_pred, average='macro'):.2f}")
# todo 5.模型保存
print("保存模型和向量化器...")
save_dir = os.path.dirname(cfg.rf_model_save_path)
if save_dir and not os.path.exists(save_dir):
    os.makedirs(save_dir)
with open(cfg.rf_model_save_path + "rf_model.pkl", 'wb') as f, open(cfg.rf_model_save_path + '/tfidf_vectorizer.pkl',
                                                                    'wb') as f1:
    pickle.dump(model, f)
    pickle.dump(tfidf, f1)
