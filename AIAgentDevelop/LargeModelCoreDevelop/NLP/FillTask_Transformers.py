"""
案例:
    演示使用 Transformers库(Hugging Face公司的产品), 来实现NLP常见的6个任务.

关于 Transformers库, 主要有3种用法:
    1. 管道方式(Pipeline)
    2. 自动模型(AutoModel)
    3. 具体模型

你要做的事儿:
    1. 共享资料中, 提供的<<预训练模型>>要先下载(同步), 然后解压(6个模型)
    2. 安装 Transformers 模块.
        pip install transformers
    3. 安装 datasets 模块.
        pip install datasets


大白话解释:
    不带任务头输出: 只给"原材料"(文本的原始特征), 适合你自己后续开发新任务.
        大白话: 买一堆手机零件 -> 你自己组装, 改装.

    带头任务头输出: 直接给'成品'(针对具体任务的结果), 适合直接用模型完成指定任务.
        大白话: 买一部现成的手机, 直接用.

我们具体要讲解的6个NLP任务:
        1. 文本分类 -> 情感分析
        2. 特征抽取
    3. 完形填空
    4. 阅读理解
    5. 文本摘要
    6. NER命名实体识别
"""
import torch
from transformers import pipeline, AutoTokenizer, AutoModelForMaskedLM, AutoModelForQuestionAnswering, AutoModel, \
    BertTokenizer,BertForMaskedLM
# todo 0.定义常量
model_name = r"E:\DailyFiles\AgentDevelopment\python\PyCharm202602\PyCharmProjects\StudyProject\AIAgentDevelop\LargeModelCoreDevelop\NLP\PretrainedModel\chinese-bert-wwm"
text = "我想明天去[MASK]家吃饭"


# todo 1.基于管道方式完成完形填空任务
# 例如: 我[MASK]你
# 例如: 我[MASK]你, 你[MASK]我        一次只能预测1个[MASK], 如果有多个[MASK], 则必须通过 循环实现.
def fill_mask_pipeline():
    # 1. 创建1个Pipeline对象.
    # 参1: 任务类型,  参2: 指定本地"预训练"模型的路径
    model = pipeline(task="fill-mask",
                     model=model_name)
    # 2.模型预测
    output = model.predict(text)
    print(f"基于管道方式output: {output}")


# todo 2.基于自动模型完成完形填空任务
def fill_mask_auto_model():
    # 1. 加载Tokenizer.
    tokenizer = AutoTokenizer.from_pretrained(model_name)
    # 2.文本转张量
    input = tokenizer.encode_plus(
        text=text,  # 待处理的文本
        return_tensors='pt',  # 返回张量类型, 默认: None, 可选: pt / tf / np
    )
    # 3. 加载模型
    model = AutoModelForMaskedLM.from_pretrained(model_name)
    # 4.模型预测
    model.eval()
    output = model(**input)
    print(f"基于自动模型output: {output}")
    print(f"\n output shape:{output.logits[0, 6]}")
    print(f"\n output shape:{output.logits.shape}")
    # 5. 获取概率最高的预测结果 -> 即: [MASK]位置的
    mask_predict_idx = torch.argmax(output.logits[0, 6])
    print(f'mask_predict_idx: {mask_predict_idx}')
    print(f'概率最高的字: {tokenizer.convert_ids_to_tokens([mask_predict_idx])}')


# todo 3.基于具体模型完成完形填空
def fill_mask_concrete_model():
    # 1.加载Tokenizer
    tokenizer = BertTokenizer.from_pretrained(model_name)
    # 2.文本转张量
    input = tokenizer.encode_plus(text, return_tensors='pt', )
    #3.加载模型
    model = BertForMaskedLM.from_pretrained(model_name)
    #4.模型预测
    model.eval()
    output = model(**input)
    print(f"基于具体模型output:{output}")
    #5.获取概率最高的预测结果 -> 即: [MASK]位置的
    mask_predict_idx = torch.argmax(output.logits[0, torch.where(input['input_ids'][0] == tokenizer.mask_token_id)[0].item()])
    print(f'mask_predict_idx: {mask_predict_idx}')
    print(f'概率最高的字: {tokenizer.convert_ids_to_tokens([mask_predict_idx])}')

if __name__ == '__main__':
    fill_mask_pipeline()
    fill_mask_auto_model()
    fill_mask_concrete_model()
