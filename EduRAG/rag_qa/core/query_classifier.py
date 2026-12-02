#!/usr/bin/env python
# -*- coding: utf-8 -*-
# @Project : AIAgentDevelop
# @File    : query_classifier.py
# @Author  : 14800
# @Time    : 2026/11/30 11:42
# @Desc    : 负责将用户查询分为“通用知识”和“专业咨询”两类，以决定查询路由到知识库还是咨询接口。本模块介绍基于 BERT 的优化实现，替换传统 TF-IDF 模型，利用 5000 条混合数据集（training_dataset_hybrid_5000.json）进行训练，并解决评估中的标签处理问题。
import json
import os

import numpy as np
import torch
from sklearn.metrics import classification_report, confusion_matrix
from sklearn.model_selection import train_test_split

from transformers import BertTokenizer, BertForSequenceClassification, TrainingArguments, Trainer

from base import logger, conf


class QueryClassifier:
    def __init__(self):
        # 初始化日志
        self.logger = logger
        # 模型训练保存位置
        self.model_path = conf.BERT_QUERY_CLASSIFIER
        # 加载 BERT 分词器
        self.tokenizer = BertTokenizer.from_pretrained(conf.BERT_BASE_CHINESE)
        # 初始化模型
        self.model = None
        # 确定设备 (GPU/MPS(苹果芯片专用)/CPU)
        self.device = torch.device(
            "cuda" if torch.cuda.is_available() else "mps" if torch.mps.is_available() else "cpu")
        # 定义标签映射
        self.label_map = {"通用知识": 0, "专业咨询": 1}
        # 加载模型
        self.load_model()

    def load_model(self):
        # 判断路径是否存在
        if os.path.exists(self.model_path):
            # 加载模型
            self.model = BertForSequenceClassification.from_pretrained(self.model_path)
            # 将模型移到指定设备
            self.model.to(self.device)
            # 记录加载成功的日志
            self.logger.info(f"加载模型:{self.model_path}")
        else:
            # 初始化新模型
            self.model = BertForSequenceClassification.from_pretrained(conf.BERT_BASE_CHINESE, num_labels=2) #从官方基座模型初始化一个新的二分类模型（离线下载）
            # self.model = BertForSequenceClassification.from_pretrained("bert-base-chinese", num_labels=2) #从官方基座模型初始化一个新的二分类模型（在线下载）
            # 将模型移到指定设备
            self.model.to(self.device)
            # 记录初始化模型的日志
            self.logger.info("初始化新 BERT 模型")

    def save_model(self):
        # 保存模型
        self.model.save_pretrained(self.model_path)
        # 保存分词器：把分词器的配置（tokenizer_config.json）、词表文件（vocab.txt）以及特殊 token 的映射关系等保存
        self.tokenizer.save_pretrained(self.model_path)
        # 记录模型和分词器成功保存
        logger.info(f"模型保存至: {self.model_path}")

    def preprocess_data(self, texts, labels):
        """
         将文本和标签进行预处理，转换为模型可接受的格式。

         Args:
             texts (List[str]): 待处理的文本列表。
             labels (List[str]): 文本对应的字符串标签列表。

         Returns:
             Tuple[BatchEncoding, List[int]]: 返回经过填充、截断的 PyTorch 张量字典
             以及转换后的数字标签列表。
         """
        encodings = self.tokenizer(
            texts,
            padding=True,  # 同一个批次句子长度补齐到相同的长度
            truncation=True,  # 超过最大长度截断
            max_length=128,  # 句子最大长度
            return_tensors="pt"  # 返回 PyTorch 张量
        )
        return encodings, [self.label_map[label] for label in labels]

    def create_dataset(self, encodings, labels):

        class Dataset(torch.utils.data.Dataset):
            def __init__(self, encodings, labels):
                self.encodings = encodings
                self.labels = labels

            def __getitem__(self, idx):
                item = {key: val[idx] for key, val in self.encodings.items()}
                item["labels"] = torch.tensor(self.labels[idx])
                return item

            def __len__(self):
                return len(self.labels)

        return Dataset(encodings, labels)

    def train_model(self, data_file="training_dataset_hybrid_5000.json"):
        """
          执行模型微调训练。

          加载 JSON 数据集，按 8:2 划分训练集和验证集，设置 TrainingArguments，
          使用 Hugging Face Trainer 进行训练。训练结束后自动保存模型并执行评估。

          Args:
              data_file (str, optional): 训练数据集的 JSON 文件路径。默认值为
                  "training_dataset_hybrid_5000.json"。

          Raises:
              FileNotFoundError: 当指定的数据集文件不存在时抛出。
        """
        # 加载数据集
        if not os.path.exists(data_file):
            logger.error(f"数据集文件 {data_file} 不存在")
            raise FileNotFoundError(f"数据集文件 {data_file} 不存在")
        with open(data_file, "r", encoding="utf-8") as f:
            data = [json.loads(value) for value in f]
        texts = [item["query"] for item in data]
        labels = [item["label"] for item in data]
        # 数据集划分
        train_texts, val_texts, train_labels, val_labels = train_test_split(
            texts, labels, test_size=0.2, random_state=42
        )
        # 数据预处理
        train_encodings, train_labels = self.preprocess_data(train_texts, train_labels)
        val_encodings, val_labels = self.preprocess_data(val_texts, val_labels)
        #创建数据集
        train_dataset = self.create_dataset(train_encodings, train_labels)
        val_dataset = self.create_dataset(val_encodings, val_labels)\

        # 设置训练参数
        training_args = TrainingArguments(
            # 设置模型和检查点保存的目录路径
            output_dir="./bert_results",
            # 设置训练的总轮数为3轮
            num_train_epochs=3,
            # 设置每个设备（GPU/CPU）上的训练批次大小为8
            per_device_train_batch_size=8,
            # 设置每个设备（GPU/CPU）上的评估批次大小为8
            per_device_eval_batch_size=8,
            # 设置学习率预热步数为500步，训练初期学习率从0逐渐增加到设定值
            warmup_steps=500,
            # 设置权重衰减系数为0.01，用于防止过拟合
            weight_decay=0.01,
            # 设置日志文件保存的目录路径
            logging_dir="./bert_logs",
            # 设置每10个训练步骤记录一次日志
            logging_steps=10,
            # 设置评估策略为每个epoch结束后进行评估
            eval_strategy="epoch",
            # 设置模型保存策略为每个epoch结束后保存
            save_strategy="epoch",
            # 设置训练结束后加载最佳模型而非最后一个模型
            load_best_model_at_end=True,
            # 设置最多保存1个检查点文件，超出时自动删除旧的
            save_total_limit=1,
            # 设置用于判断最佳模型的指标为评估损失
            metric_for_best_model="eval_loss",
            # 禁用FP16混合精度训练，使用FP32精度
            fp16=False,
        )
        # 初始化 Trainer
        trainer = Trainer(
            # 传入要训练的模型实例
            model=self.model,
            # 传入上面定义的训练参数配置
            args=training_args,
            # 传入训练数据集
            train_dataset=train_dataset,
            # 传入验证数据集，用于训练过程中评估模型性能
            eval_dataset=val_dataset,
            # 传入计算评估指标的函数，用于在验证集上计算准确率等指标
            compute_metrics=self.compute_metrics
        )
        # 训练模型
        logger.info("开始训练 BERT 模型...")
        trainer.train()
        self.save_model()

        # 评估模型
        self.evaluate_model(val_texts, val_labels)

    def compute_metrics(self, eval_pred):
        """
        计算验证集评估指标。

        Args:
            eval_pred (EvalPrediction): 包含模型预测 logits 和真实标签的元组。

        Returns:
            dict: 包含 accuracy 指标的字典。
        """
        logits, labels = eval_pred
        predictions = np.argmax(logits, axis=-1)
        accuracy = (predictions == labels).mean()
        return {"accuracy": accuracy}

    def evaluate_model(self, texts, labels):
        """
        对指定文本和标签进行深度评估，并输出分类报告和混淆矩阵。

        Args:
            texts (List[str]): 待评估的文本列表。
            labels (List[int]): 文本对应的真实数字标签列表。
        """
        #数据预处理: 仅对 texts 进行分词，labels 已为数字
        encodings  = self.tokenizer(
            texts,
            padding=True,
            truncation=True,
            max_length=128,
            return_tensors="pt"
        )
        dataset = self.create_dataset(encodings, labels)

        trainer = Trainer(model=self.model)
        predictions = trainer.predict(dataset)
        pred_labels = np.argmax(predictions.predictions, axis=-1)
        true_labels = labels  # 直接使用数字标签

        logger.info("分类报告:")
        logger.info(classification_report(
            true_labels,
            pred_labels,
            labels=[0, 1],
            target_names=["通用知识", "专业咨询"]
        ))
        logger.info("混淆矩阵:")
        logger.info(confusion_matrix(true_labels, pred_labels))

    def predict_category(self,query):
        """
        对单条用户查询进行类别预测。

        Args:
            query (str): 用户输入的查询文本。

        Returns:
            str: 预测的类别名称（"通用知识" 或 "专业咨询"）。若模型未加载，
                则默认返回 "通用知识"。
        """
        #检查模型是否加载
        if  self.model is None:
            # 模型未加载，记录错误
            logger.error("模型未训练或加载")
            # 默认返回通用知识
            return "通用知识"
        #对查询进行编码
        encoding = self.tokenizer(query, truncation=True, padding=True, max_length=128, return_tensors="pt")
        encoding.to(self.device)
        #获取预测结果
        with torch.no_grad():
            # 获取模型输出
            outputs = self.model(**encoding)
            # 获取预测结果
            prediction = torch.argmax(outputs.logits, dim=1).item()
        # 根据预测结果返回类别
        return "专业咨询" if prediction == 1 else "通用知识"

if __name__ == '__main__':
    # 初始化查询分类器
    classifier = QueryClassifier()
    # 测试preprocess_data()
    texts = ["1024乘以768等于多少？", "Python如何读取CSV文件？"]
    labels = ["通用知识", "通用知识"]
    encodings, labels = classifier.preprocess_data(texts, labels)
    # 测试train_model()
    # classifier.train_model("../classify_data/model_generic_5000.json")
    #测试predict_category()
    print(classifier.predict_category("解释一下什么是RESTful API。"))
