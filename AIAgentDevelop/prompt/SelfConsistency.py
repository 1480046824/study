from openai import OpenAI

"""
自我一致性
自我一致性（Self-Consistency） 是提示词工程里一个比较关键的策略，主要是为了解决 大模型推理过程不稳定、容易出现不同答案 的问题
在提示词工程里，自我一致性指的是：不是只生成一个答案，而是让大模型生成多个不同的推理路径。然后对这些推理路径的最终答案进行 投票/聚合，选择出现次数最多或者最合理的答案。这样可以减少“单条思路出错”的风险，提高整体的正确率。
特点：
错误少：多样化推理路径，再进行投票，降低随机错误。
性能强：适合复杂推理任务
"""
# 1. 创建OpenAI对象
client = OpenAI(
    api_key="sk-09a1e23ce8b44b69aaff35ce58a6c744",
    base_url="http://localhost:11434/v1"
)
# 1.准备问题：
question = """
北京到上海最快的交通方式是那种？
"""
# 2.根据问题让模型产生3个解题的思路，然后保存到列表中。
sp1 = F"""你是一个旅游线路规划高手。请用3种不同的方法来推理这个问题，只需给出推理思路，不需要解答。思路需要简洁明了，并且合理有效。
        输出格式为：["思路1","思路2","思路3"]
        严格按照格式输出,必须使用列表！！！
        例如：
        用户说：上海到西安最快的交通方式是那种？
        你回答：["从上海出发，乘坐高铁前往西安，通常 fastest，因为高铁连接两个主要城市","考虑飞机，上海到西安 terminal， fastest选项，飞行时间短","步行速度较慢，作为第三种选择。"]     
        """
chat_completion = client.chat.completions.create(
    model="deepseek-r1:1.5b",
    messages=[
        {"role": "system", "content": sp1},
        {"role": "user", "content": question},
    ]
)
model_solution = chat_completion.choices[0].message.content
print(f"模型回答的思路如下{model_solution}")

# 3.循环列表根据三个思路询问模型，产生3个结果保存到列表。
results = []
for solution in eval(model_solution):
    sp2 = f"""
                你是一个旅游线路规划高手。请根据用户提供的思路来解决这个问题。只输出答案即可。
                例如：
                用户说：飞机从北京西站飞往上海terminal，飞行时间最短
                你回答：飞机
            """
    chat_completion_solution = client.chat.completions.create(
        model="deepseek-r1:1.5b",
        messages=[
            {"role": "system", "content": sp2},
            {"role": "user", "content": solution},
        ]
    )
    results.append(chat_completion_solution.choices[0].message.content)
    print(f"模型回答的结果为：{chat_completion_solution.choices[0].message.content}")
    print(f"结果容器：{results}")

# 3.根据结果让模型投票选择其中的一个结果当做最终结果。
sp3 = f"""
                你是一个公正的投票专家，能够根据用户输入的list格式的多个答案进行投票，哪个答案出现的次数最多
                你就返回哪个答案，需要注意，返回的答案只需要有计算结果就行，不要有过程。
                 例如：
                用户说：[飞机,飞机,动车]
                你回答：飞机
                """
chat_completion_vote = client.chat.completions.create(
        model="deepseek-r1:1.5b",
        messages=[
            {"role": "system", "content": sp3},
            {"role": "user", "content": str(results)},
        ])
print(f"模型投票的结果为：{chat_completion_vote.choices[0].message.content}")