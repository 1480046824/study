#!/usr/bin/env python
# -*- coding: utf-8 -*-
# @Project : AIAgentDevelop
# @File    : generate_query_dataset_hybrid.py
# @Author  : 14800
# @Time    : 2026/12/2 11:19
# @Desc    :EduRAG 系统中用于生成训练数据集的核心脚本，旨在为 QueryClassifier 提供 6000 条高质量数据（“通用知识”和“专业咨询”各 3000 条）。通过规则模板和 Qwen-Plus 模型的混合生成，结合进度条和分阶段保存，本脚本确保了生成效率和数据可靠性。

# generate_query_dataset_hybrid.py
import json
import random
import re
import os
from openai import OpenAI
from dotenv import load_dotenv
from tqdm import tqdm
import time

from base import conf

# 加载环境变量
load_dotenv()

# 初始化Qwen-Plus客户端
client = OpenAI(
    api_key=conf.DASHSCOPE_API_KEY,
    base_url=conf.DASHSCOPE_BASE_URL,
)

# 同义词词典
synonym_dict = {
    "什么": ["什么", "啥是", "如何解释", "具体是什么", "请解释"],
    "课程": ["课程", "培训课程", "课程安排", "教学内容", "课"],
    "学费": ["学费", "费用", "报名费", "学习费用", "价格", "收费"],
    "大纲": ["大纲", "课程内容", "教学计划", "讲义"],
    "师资": ["师资", "教师团队", "讲师阵容", "师资力量", "老师", "讲师"],
    "培训": ["培训", "辅导", "学习计划", "教育课程"],
    "在哪里": ["在哪里", "位于何处", "设在何地", "在哪"],
    "介绍": ["介绍", "说明", "讲解", "概述", "讲讲", "说说"],
    "请问": ["请问", "能否告知", "是否可以告诉我", "麻烦说下"],
    "原理": ["原理", "基本思想", "工作机制"],
    "写一个": ["写一个", "编写一个", "生成一个", "创建一个"],
    "等于多少": ["等于多少", "是多少", "结果是啥", "得多少"],
    "如何": ["如何", "怎样", "咋样"],
    "需要": ["需要", "要", "得有", "必须具备"],
    "基础": ["基础", "前提", "背景", "基本知识"]
}

def apply_synonym_variation(text, replace_prob=0.5):
    """对文本进行同义词随机替换，增加查询表达的多样性。

       基于全局 synonym_dict，对 text 中出现的每个同义词键（按单词边界匹配），
       以一定概率替换为随机同义词，从而丰富语料表达形式。

       Args:
           text (str): 待处理的原始文本。
           replace_prob (float, optional): 每个匹配词被替换的概率，取值 [0, 1]。
               默认为 0.5。

       Returns:
           str: 完成同义词替换后的文本。

       Example:
           >>> apply_synonym_variation("什么是AI？", replace_prob=1.0)
           '啥是AI？'
       """
    for word, synonyms in synonym_dict.items():
        pattern = r"\b" + re.escape(word) + r"\b"
        def repl(match):
            if random.random() < replace_prob:
                return random.choice(synonyms)
            return match.group(0)
        text = re.sub(pattern, repl, text)
    return text

# 规则生成部分
def generate_generic_query_rule():
    """规则生成通用知识查询"""
    templates = [
        "什么{concept}？",
        "{concept}的定义是什么？",
        "请解释{concept}的原理。",
        "如何运用{concept}？",
        "计算{num1}+{num2}等于多少？",
        "写一个{lang}的{func}函数",
        "为什么{thing}是{state}？"
    ]
    concepts = ["AI", "Transformer模型", "Python", "递归", "算法复杂度", "数据结构", "机器学习"]
    langs = ["Python", "Java", "C++"]
    funcs = ["排序", "计算", "打印"]
    things = ["太阳", "水", "风"]
    states = ["热的", "流动的", "无形的"]
    nums = list(range(1, 100))

    t = random.choice(templates)
    if "{concept}" in t:
        replacements = {"concept": random.choice(concepts)}
    elif "{num1}" in t:
        replacements = {"num1": random.choice(nums), "num2": random.choice(nums)}
    elif "{lang}" in t:
        replacements = {"lang": random.choice(langs), "func": random.choice(funcs)}
    elif "{thing}" in t:
        replacements = {"thing": random.choice(things), "state": random.choice(states)}
    else:
        replacements = {}

    query = t.format(**replacements)
    return apply_synonym_variation(query)

def generate_professional_query_rule():
    """规则生成专业咨询查询"""
    templates = [
        "请问{subject}课程的学费是多少？",
        "{subject}的课程大纲是什么？",
        "{subject}培训的学习周期有多长？",
        "请介绍一下{subject}培训的主要项目内容。",
        "请问{subject}培训地点在哪里？"
    ]
    subjects = ["JAVA", "AI", "测试", "Web前端", "Python", "大数据", "DevOps"]
    t = random.choice(templates)
    query = t.format(subject=random.choice(subjects))
    return apply_synonym_variation(query)

# 大模型生成部分
def generate_with_qwen(prompt):
    """调用Qwen-Plus生成查询，添加超时控制"""
    try:
        completion = client.chat.completions.create(
            model="qwen-plus",
            messages=[{"role": "user", "content": prompt}],
            temperature=0.9,
            timeout=10
        )
        return completion.choices[0].message.content.strip()
    except Exception as e:
        print(f"Qwen-Plus调用失败: {e}")
        return None

def generate_generic_query_qwen():
    """使用Qwen-Plus生成通用知识查询"""
    prompt = """
    你是一个用户，生成一个“通用知识”类的查询，涉及数学计算、代码生成/纠错、概念与原理或常识性问题。
    示例：
    - “3+5等于多少？”
    - “写一个Python排序函数”
    - “什么是神经网络？”
    - “太阳为什么是热的？”
    请生成一个类似的查询，直接返回查询文本，不要多余说明。
    """
    return generate_with_qwen(prompt)

def generate_professional_query_qwen():
    """使用Qwen-Plus生成专业咨询查询"""
    prompt = """
    你是一个用户，生成一个“专业咨询”类的查询，涉及IT教育培训（如课程详情、师资、费用、周期、地点等）。
    示例：
    - “JAVA课程费用多少？”
    - “AI培训有哪些老师？”
    - “测试课程什么时候开课？”
    请生成一个类似的查询，直接返回查询文本，不要多余说明。
    """
    return generate_with_qwen(prompt)

# 保存数据集
def save_dataset(dataset, filename, stage_name):
    """保存数据集到指定文件"""
    with open(filename, "w", encoding="utf-8") as f:
        json.dump(dataset, f, ensure_ascii=False, indent=2)
    print(f"{stage_name}：已保存 {len(dataset)} 条数据到 {filename}")

def generate_training_dataset(total_samples=6000):
    """生成6000条训练数据，规则和大模型各占一半，每1500条保存"""
    num_per_category = total_samples // 2  # 3000
    num_rule = num_per_category // 2  # 1500
    num_qwen = num_per_category - num_rule  # 1500

    generic_samples = []
    professional_samples = []
    generic_set = set()
    professional_set = set()

    # 规则生成 - 通用知识
    print("生成规则通用知识数据...")
    with tqdm(total=num_rule, desc="Rule-based Generic") as pbar:
        while len(generic_samples) < num_rule:
            q = generate_generic_query_rule()
            if q not in generic_set:
                generic_set.add(q)
                generic_samples.append({"query": q, "label": "通用知识"})
                pbar.update(1)
    save_dataset(generic_samples, "rule_generic_1500.json", "规则通用知识")

    # 规则生成 - 专业咨询
    print("生成规则专业咨询数据...")
    with tqdm(total=num_rule, desc="Rule-based Professional") as pbar:
        while len(professional_samples) < num_rule:
            q = generate_professional_query_rule()
            if q not in professional_set:
                professional_set.add(q)
                professional_samples.append({"query": q, "label": "专业咨询"})
                pbar.update(1)
    save_dataset(professional_samples, "rule_professional_1500.json", "规则专业咨询")

    # Qwen-Plus生成 - 通用知识
    print("生成Qwen-Plus通用知识数据...")
    with tqdm(total=num_qwen, desc="Qwen-based Generic") as pbar:
        while len(generic_samples) < num_per_category:
            q = generate_generic_query_qwen()
            if q and q not in generic_set:
                generic_set.add(q)
                generic_samples.append({"query": q, "label": "通用知识"})
                pbar.update(1)
            time.sleep(0.5)  # 避免 API 限流
    save_dataset(generic_samples, "generic_3000.json", "通用知识（规则+Qwen）")

    # Qwen-Plus生成 - 专业咨询
    print("生成Qwen-Plus专业咨询数据...")
    with tqdm(total=num_qwen, desc="Qwen-based Professional") as pbar:
        while len(professional_samples) < num_per_category:
            q = generate_professional_query_qwen()
            if q and q not in professional_set:
                professional_set.add(q)
                professional_samples.append({"query": q, "label": "专业咨询"})
                pbar.update(1)
            time.sleep(0.5)  # 避免 API 限流
    save_dataset(professional_samples, "professional_3000.json", "专业咨询（规则+Qwen）")

    # 合并并混洗
    dataset = generic_samples + professional_samples
    random.shuffle(dataset)
    final_filename = "training_dataset_hybrid_6000.json"
    save_dataset(dataset, final_filename, "最终数据集")
    return dataset

if __name__ == "__main__":
    dataset = generate_training_dataset(total_samples=6000)
    print(f"成功生成 {len(dataset)} 条训练数据，保存在 training_dataset_hybrid_6000.json 文件中。")
    # 输出前10条作为示例
    for item in dataset[:10]:
        print(json.dumps(item, ensure_ascii=False))
