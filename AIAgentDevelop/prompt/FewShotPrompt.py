from openai import OpenAI
"""
少样本提示
Few-Shot提示通过 1-3 个参考示例引导模型理解模式，使模型实现了更好的性
"""
# 1. 创建OpenAI对象
client = OpenAI(
    api_key="sk-09a1e23ce8b44b69aaff35ce58a6c744",
    base_url="http://localhost:11434/v1"
)

sp = """
你是一个美食家，擅长做各种中式菜品，如果给你一个食材，你帮我输出这个食材的三种做法，三种做法放在列表里。
严格要求只能输出菜名，不能有其他任何信息。
例如：用户说：萝卜
你回答：['凉拌萝卜丝','清炒萝卜丝','萝卜炖豆腐']
"""
up = "西红柿"
# 2. 创建ChatCompletion对象(流式输出)
chat_completion = client.chat.completions.create(
    model="deepseek-r1:1.5b",
    messages=[
        {"role": "system", "content": sp},
        {"role": "user", "content": up}
    ]
    ,stream = True
)
# todo流式输出需要遍历每个部分（chunk）
for chunk in chat_completion:
    print(chunk.choices[0].delta.content,end="",flush=True)
