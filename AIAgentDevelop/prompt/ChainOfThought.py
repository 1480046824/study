from openai import OpenAI
"""
思维链
Chain-of-Thought 是一种提示技术，通过展示中间推理步骤来解决复杂问题。这种方法可以帮助模型更好得推理和生成答案。可以将其与少样本提示相结合，以获得更好的结果。
"""

# 1. 创建OpenAI对象
client = OpenAI(
    api_key="sk-09a1e23ce8b44b69aaff35ce58a6c744",
    base_url="http://localhost:11434/v1"
)
sp = """
你是一个数学老师，请帮我解答如下数学题,让我们一步步思考。
例如：
用户问：自习室里有10个同学，走了3个同学，又来了5个同学，请问现在又几个同学？
你回答：有10个，走了3个，10-3=7，又来5个，7+5=12，最后回答：现在有12个同学
"""
up = "树上有7个猴，下来2只猴，又上去3只猴，问现在又几只猴?"

chat_completion = client.chat.completions.create(
    model="deepseek-r1:1.5b",
    messages=[
        {"role": "system", "content": sp},
        {"role": "user", "content": up},
    ]
)
print(chat_completion.choices[0].message.content)
