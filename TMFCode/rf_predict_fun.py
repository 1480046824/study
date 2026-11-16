"""
用于实现：单条原样本预测API接口
"""
import pickle

import fasttext
import jieba
import pandas as pd
import torch
import rf_train_llm

from bert_classifier_model import BertClassifier
from bilstm_classifer_model import BiLSTMClassifier
from config import Config
from flask import Flask, request, jsonify


# todo 0.加载配置文件
cfg = Config()
# todo 1.加载模型和向量化器
#1.1随机森林模型和向量化器加载
with open(cfg.basic_model_save_path, 'rb') as model_file, open(
        cfg.tfidf_vectorizer_save_path, 'rb') as vectorizer_file:
    model_basic = pickle.load(model_file)
    vectorizer = pickle.load(vectorizer_file)
#1.2fasttext模型加载: 词级别准确率高所以使用词级别模型预测
model_fasttext_word = fasttext.load_model(cfg.fasttext_model_save_path)
#1.3bert模型和分词器加载
tokenizer_bert = cfg.tokenizer
model_bert = BertClassifier().to(cfg.device)
# weights_only=True 表示: 只加载模型权重, 规避pickle安全风险.
model_bert.load_state_dict(torch.load(cfg.rf_bert_model_save_path,weights_only=True))
model_bert.eval()# 设置模型为评估模式
#1.4bilstm模型和分词器加载
tokenizer_bilstm = cfg.tokenizer
model_bilstm = BiLSTMClassifier().to(cfg.device)
# weights_only=True 表示: 只加载模型权重, 规避pickle安全风险.
model_bilstm.load_state_dict(torch.load(cfg.rf_bilstm_model_save_path,weights_only=True))
model_bilstm.eval()# 设置模型为评估模式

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
#2.3bert模型文本预测
def predict_bert(data):
    #提取文本
    text = data["text"]
    if not text.strip():
        return {"text": text, "pred_class": None}
    #分词并编码
    text_tokens = tokenizer_bert.encode_plus(text, return_tensors="pt")
    input_ids = text_tokens["input_ids"].to(cfg.device)
    attention_mask = text_tokens["attention_mask"].to(cfg.device)
    with torch.no_grad():
        #前向传播获取预测值
        logits = model_bert(input_ids, attention_mask)
        #获取预测结果（logits 的形状是 [batch_size, num_classes]）
        predict_idx = torch.argmax(logits).cpu().item()
        #获取对应标签
        data['pred_class'] = cfg.class_list[predict_idx]
    return data
#2.4llm模型文本预测
def predict_llm(data):
    data['pred_class'] = rf_train_llm.classify_news(data["text"])["category"]
    return data
#2.5bilstm模型文本预测
def predict_bilstm(data):
    #提取文本
    text = data["text"]
    if not text.strip():
        return {"text": text, "pred_class": None}
    #分词并编码
    text_tokens = tokenizer_bilstm.encode_plus(text, return_tensors="pt")
    input_ids = text_tokens["input_ids"].to(cfg.device)
    attention_mask = text_tokens["attention_mask"].to(cfg.device)
    with torch.no_grad():
        #前向传播获取预测值
        logits = model_bilstm(input_ids, attention_mask)
        #获取预测结果（logits 的形状是 [num_classes]）
        predict_idx = torch.argmax(logits).cpu().item()
        #获取对应标签
        data['pred_class'] = cfg.class_list[predict_idx]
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
#3.3bert模型app服务
@app.route('/predict/bert', methods=['POST'])
def predict_bert_api():
    # 获取 JSON 输入
    data = request.get_json()
    if not data or 'text' not in data:
        return jsonify({'error': 'Missing text field in JSON'}), 400
    # 调用预测函数
    result = predict_bert(data)
    # 返回 JSON 结果
    return jsonify(result)
#3.4llm模型app服务
@app.route('/predict/llm', methods=['POST'])
def predict_llm_api():
    # 获取 JSON 输入
    data = request.get_json()
    if not data or 'text' not in data:
        return jsonify({'error': 'Missing text field in JSON'}), 400
    # 调用预测函数
    result = predict_llm(data)
    # 返回 JSON 结果
    return jsonify(result)
#3.5bilstm模型app服务
@app.route('/predict/bilstm', methods=['POST'])
def predict_bilstm_api():
    # 获取 JSON 输入
    data = request.get_json()
    if not data or 'text' not in data:
        return jsonify({'error': 'Missing text field in JSON'}), 400
    # 调用预测函数
    result = predict_bilstm(data)
    # 返回 JSON 结果
    return jsonify(result)

if __name__ == '__main__':
    #测试predict_basic函数
    # print(predict({"text": "《英雄联盟》激情只等你的加入！"}))
    #测试predict_fasttext函数
    # print(predict_fasttext({"text": "《英雄联盟》激情只等你的加入！"}))
    #启动服务
    app.run(host='localhost', port=8001, debug=True)
