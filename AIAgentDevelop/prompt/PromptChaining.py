from anaconda_navigator.widgets.lists import content
from openai import OpenAI

"""
链式提示
链式提示一个任务被分解为多个子任务，根据子任务创建一系列提示操作.
特点：
增强效果：把复杂任务分解为多个子步骤，每个步骤由单独的提示完成。通过分阶段处理，往往能获得更准确、更高质量的最终输出。
结果可控：相比一次性生成，链式方式更容易检查、修改和优化中间结果。
"""


# 封装了一个调用deepseek模型的函数
def call_deepseek(messages: list):
    # 1. 创建OpenAI对象
    client = OpenAI(
        api_key="sk-09a1e23ce8b44b69aaff35ce58a6c744",
        base_url="http://localhost:11434/v1"
    )
    # 2. 创建ChatCompletion对象
    chat_completion = client.chat.completions.create(
        model="deepseek-r1:1.5b",
        messages=messages
    )
    return chat_completion.choices[0].message.content


# 1.抽取关键信息
sp = """
你是一个信息抽取专家。请从下面的文本中提取出关键要点，包括：研究背景、研究方法、研究结果、结论。
'''
近年来，深度学习在自然语言处理中的应用取得了突破性进展。本文提出了一种基于注意力机制的改进模型，并在文本分类任务中进行实验。实验结果表明，该方法相比传统方法提高了5%的准确率。研究结论显示，注意力机制能够显著提升模型的表达能力。
'''
"""
messages = [
    {"role": "system", "content": sp},
]
chat_completion = call_deepseek(messages)
print(f"抽取关键信息:{chat_completion}")
# 2.组织要点，转化为摘要草稿
sp1 = """
你是一个学术写作助手。请根据以下要点，生成一段逻辑清晰的学术摘要草稿。
'''
- 背景：深度学习在NLP中的应用快速发展  
- 方法：提出基于注意力机制的改进模型  
- 结果：文本分类任务准确率提高5%  
- 结论：注意力机制提升了模型的表达能力
'''
"""
messages1 = [
    {"role": "system", "content": sp1},
    {"role": "user", "content": chat_completion}
]
chat_completion1 = call_deepseek(messages1)
print(f"组织要点:{chat_completion1}")
# 3.优化摘要
sp2 = """
你是一个学术语言优化专家。请将以下摘要优化，使其更加简洁、正式且符合学术论文摘要的风格。
"""
messages2 = [
    {"role": "system", "content": sp2},
    {"role": "user", "content": chat_completion1}
]
chat_completion2 = call_deepseek(messages2)
print(f"优化摘要:{chat_completion2}")
