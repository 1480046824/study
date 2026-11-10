"""
ReAct 语言模型中协同推理与行动
ReAct 框架赋予了模型一种“三思而后行”的能力。它将模型的响应过程分解为三个关键部分：
    Thought (思考): 模型首先会分析当前的任务和已有的信息，进行内在的推理和规划。它会思考“我需要做什么？”、“我缺少什么信息？”、“下一步该怎么办？”。
    Act (行动): 根据“思考”的结果，模型会决定并执行一个具体的“行动”。这个行动通常是向外部工具（如搜索引擎、数据库、计算器，甚至是你代码中的“知识库”）发起查询，以获取完成任务所需的额外信息。
    Observation (观察): 模型接收并“观察”执行“行动”后返回的结果。这个结果会成为下一步“思考”的新依据。
特点：
    动态：适合需要查询的场景。
    灵活：逐步调整。
"""
import re

from openai import OpenAI
import datetime
import time


# 装了一个调用deepseek模型的函数
def call_deepseek(messages: list):
    client = OpenAI(
        api_key="sk-09a1e23ce8b44b69aaff35ce58a6c744",
        base_url="http://localhost:11434/v1",
    )
    chat_completions = client.chat.completions.create(
        model="deepseek-r1:7b",
        messages=messages
    )
    return chat_completions.choices[0].message.content
# 装了一个调用qwen模型的函数
def call_qwen(messages: list):
    client = OpenAI(
        api_key="sk-09a1e23ce8b44b69aaff35ce58a6c744",
        base_url="http://localhost:11434/v1",
    )
    chat_completions = client.chat.completions.create(
        model="qwen2.5:7b",
        messages=messages
    )
    return chat_completions.choices[0].message.content

# 封装获取当前时间的函数
def get_current_date(*args, **kwargs):
    return datetime.datetime.now().strftime("%m月")


# 封装获取节假日的函数(根据月份查询)
def search_holidays(month,*args, **kwargs):
    """
     查询指定月份的法定节假日
     month: 月份字符串，如 "9月"
     """
    # 模拟节假日数据（实际应用中应调用真实API）
    holidays = {
        "1月": ["元旦：1月1日"],
        "2月": ["春节：1月28日-2月3日"],
        "3月": [],
        "4月": ["清明节：4月4日-6日"],
        "5月": ["劳动节：5月1日-5日", "端午节：5月31日-6月2日"],
        "6月": [],
        "7月": [],
        "8月": [],
        "9月": [],  # 2025年9月没有法定节假日
        "10月": ["中秋节：10月6日-8日", "国庆节：10月1日-7日"],
        "11月": [],
        "12月": ["元旦：12月31日"]  # 实际元旦在1月，这里仅作示例
    }
    return holidays.get(month)


# 工具注册
TOOLS = {
    "get_current_date": get_current_date,
    "search_holidays": search_holidays
}

# ReAct主循环
def react_solve(question):
    max_iterations = 5
    steps= [] # 用来存储每一步的输出
    for i in range(max_iterations):
        #构建上下文
        context = "\n".join(steps)

        #构建提示词
        sp = f"""
        你是一个使用ReAct范式的智能代理，必须按以下格式输出：
        Thought: <你的思考>
        Action: <要执行的动作，从 [{', '.join(TOOLS.keys())}] 中选择，或 Final Answer>
        Action Input: <动作输入>

        当前上下文：
        {context}
        """
        messages = [
            {"role": "system", "content": sp},
            {"role": "user", "content": question}
        ]

        # 调用deepseek模型
        chat_completions_output = call_deepseek(messages)
        print(f"大模型第{i+1}步输出:{chat_completions_output}")
        # 解析输出
        thought_match = re.search(r"Thought:\s*(.*)",chat_completions_output)
        action_match = re.search(r"Action:\s*(.*)", chat_completions_output)
        input_match = re.search(r"Action Input:\s*(.*)", chat_completions_output)
        # 防止解析失败导致程序崩溃，并让模型有机会重新生成正确格式
        if not thought_match or  not action_match:
            steps.append(f"Error: 无法解析输出格式。输出: {chat_completions_output}")
            continue
        thought = thought_match.group(1).strip()
        action = action_match.group(1).strip()
        action_input = input_match.group(1).strip()
        print(f"***thought_match：{thought} \n ***action_match: {action}  \n ***input_match:{action_input} ")

        #记录步骤
        steps.append(f"Thought:{thought}")
        steps.append(f"Action:{action}")

        #如果是最终答案，则任务完成最终答案
        if action == "Final Answer":
            return action_input

        #执行工具
        if action in TOOLS.keys():
            print(f"执行工具: {action} | 输入: {action_input}")
            result= TOOLS[action](action_input if action_input else "")
            steps.append(f"Action Input: {action_input}")
            steps.append(f"Observation: {result}")
            time.sleep(0.5)  # 避免频繁调用
            print(f"Observation: {result}\n")
        else:
            result = f"无效动作: {action}"
            steps.append(f"Action Input: {action_input}")
            steps.append(f"Observation: {result}")
            print(f"Observation: {result}\n")
    # 超出最大迭代次数
    final_answer = "无法在限定步数内完成任务。"
    print(f"❌ 任务失败: {final_answer}")
    return final_answer


if __name__ == "__main__":
    # print(search_holidays(get_current_date()))
    # print(', '.join(TOOLS.keys()))
    print(react_solve("这个月有几个法定节假日？分别是什么？"))

