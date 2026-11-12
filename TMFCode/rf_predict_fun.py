"""
用于实现：单条原样本预测API接口
"""
import pickle

import fasttext
import jieba
import pandas as pd

from config import Config
from flask import Flask, request, jsonify

# todo 0.加载配置文件
cfg = Config()
# todo 1.加载模型和向量化器
#1.1随机森林模型和向量化器加载
with open(cfg.rf_model_save_path + 'rf_model.pkl', 'rb') as model_file, open(
        cfg.rf_model_save_path + '/tfidf_vectorizer.pkl', 'rb') as vectorizer_file:
    model_basic = pickle.load(model_file)
    vectorizer = pickle.load(vectorizer_file)
#1.2fasttext模型加载: 词级别准确率高所以使用词级别模型预测
model_fasttext_word = fasttext.load_model(cfg.rf_model_save_path + r"/rf_model_fasttext_word_20261112.bin")

# todo 2.文本预测
#2.1随机森林模型文本预测
def predict_basic(data):
    # todo 2.文本张量表示
    #文本分词
    word = [" ".join(jieba.lcut(data["text"])[:30])]
    #将文本转换为数值特征
    features  = vectorizer.transform(word)
    #todo 3.模型预测
    #模型预测
    y_pred = model_basic.predict(features)
    #转换预测结果
    data['pred_class'] = pd.read_csv(cfg.class_datapath).iloc[y_pred[0]].values[0]
    return data
#2.2fasttext模型文本预测
def predict_fasttext(data):
    data['pred_class'] = model_fasttext_word.predict(data["text"])[0][0][9:]
    return data

#todo 3.创建app服务
app = Flask(__name__)
#3.1随机森林模型app服务
#引入路由模块
@app.route('/predict/basic', methods=['POST'])
def predict_basic_api():
    # 获取 JSON 输入
    data = request.get_json()
    if not data or 'text' not in data:
        return jsonify({'error': 'Missing text field in JSON'}), 400
    # 调用预测函数
    result = predict_basic(data)
    # 返回 JSON 结果
    return jsonify(result)
#3.2fasttext模型app服务
@app.route('/predict/fasttext', methods=['POST'])
def predict_fasttext_api():
    # 获取 JSON 输入
    data = request.get_json()
    if not data or 'text' not in data:
        return jsonify({'error': 'Missing text field in JSON'}), 400
    # 调用预测函数
    result = predict_fasttext(data)
    # 返回 JSON 结果
    return jsonify(result)


if __name__ == '__main__':
    #测试predict_basic函数
    # print(predict({"text": "《英雄联盟》激情只等你的加入！"}))
    #测试predict_fasttext函数
    # print(predict_fasttext({"text": "《英雄联盟》激情只等你的加入！"}))
    #启动服务
    app.run(host='localhost', port=8001, debug=True)
