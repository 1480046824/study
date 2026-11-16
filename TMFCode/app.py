"""
使用streamlit实现前端测试接口
"""
import streamlit as st
import requests
import time

# 设置页面标题
st.title("文本分类预测")

#模型选择组件
model_type = st.selectbox(
    "请选择要使用的模型：",
    ("随机森林模型", "FastText模型","BERT模型","LLM模型","BiLSTM模型")
)

# 创建输入框
text_input = st.text_area("请输入要预测的文本：", "中国人民公安大学2012年硕士研究生目录及书目")

# 创建预测按钮
if st.button("预测"):
    # 构造请求数据
    data = {'text': text_input}
    if model_type == "随机森林模型":
        url = 'http://localhost:8001/predict/basic'
    elif model_type == "BERT模型":
        url = 'http://localhost:8001/predict/bert'
    elif model_type == "BiLSTM模型":
        url = 'http://localhost:8001/predict/bilstm'
    elif model_type == "LLM模型":
        url = 'http://localhost:8001/predict/llm'
    else:
        url = 'http://localhost:8001/predict/fasttext'
    # 记录开始时间
    start_time = time.time()

    try:
        # 发送 POST 请求
        response = requests.post(url, json=data)
        # 计算耗时（毫秒）
        elapsed_time = (time.time() - start_time) * 1000

        # 检查响应状态
        if response.status_code == 200:
            result = response.json()
            st.success(f"预测结果: {result['pred_class']}")
            st.info(f"请求耗时: {elapsed_time:.2f} ms")
        else:
            st.error(f"请求失败: {response.json()['error']}")
    except Exception as e:
        st.error(f"请求出错: {str(e)}")

# 运行提示
st.write("请确保 Flask API 服务已在 localhost:8001 运行")