from openai import OpenAI

"""
零样本提示
Zero-Shot 提示不提供示例，直接靠模型预训练知识完成任务
"""

# 1. 创建OpenAI对象
# todo 访问本地的ollama服务器 : http://localhost:11434/v1
client = OpenAI(
    api_key="sk-09a1e23ce8b44b69aaff35ce58a6c744",
    base_url="http://localhost:11434/v1"
)
# 2. 创建ChatCompletion对象
chat_completion = client.chat.completions.create(
    model="deepseek-r1:1.5b",
    messages=[
        {"role": "user", "content": "你是谁？"}
    ]
)
# 3. 获取结果
print(chat_completion.choices[0].message.content)
