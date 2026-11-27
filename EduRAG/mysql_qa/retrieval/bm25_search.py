#!/usr/bin/env python
# -*- coding: utf-8 -*-
# @Project : AIAgentDevelop
# @File    : bm25_search.py
# @Author  : 14800
# @Time    : 2026/11/27 10:47
# @Desc    : 基于 BM25 算法和 Softmax 归一化的文本检索模块，用于从问题库中检索与查询最匹配的答案。模块结合 Redis 缓存和 MySQL 数据库，支持问题加载、分词、BM25 评分、Softmax 归一化，并记录操作日志
import numpy as np
from rank_bm25 import BM25Okapi

from base import logger
from cache.redis_client import RedisClient
from db.mysql_client import MySQLClient
from utils.preprocess import preprocess_text


class BM25Search:
    def __init__(self,redis_client, mysql_client):
        """
        初始化 BM25 搜索引擎。

        该类负责从 Redis 缓存或 MySQL 数据库中加载问答数据，构建 BM25 索引，
        并提供基于 BM25 算法的相似问题检索功能。检索结果会利用 Softmax 进行
        概率归一化，以便通过阈值判断是否命中。

        Args:
            redis_client (Any): Redis 客户端实例，需实现 get_answer、get_data、set_data 方法。
            mysql_client (Any): MySQL 客户端实例，需实现 fetch_questions、fetch_answer 方法。
        """
        #初始化日志
        self.logger = logger
        #初始化mysql
        self.mysql_client = mysql_client
        #初始化redis
        self.redis_client = redis_client
        # 初始化 BM25 模型
        self.bm25 = None
        # 初始化问题列表
        self.questions = None
        # 初始化原始问题
        self.original_questions = None
        # 加载数据
        self._load_data()

    def _load_data(self):
        """
               从 Redis 或 MySQL 加载问答数据，并初始化 BM25 模型。

               优先尝试从 Redis 读取原始问题和分词后的问题。如果 Redis 中缺失数据，
               则从 MySQL 拉取原始问题，进行分词处理，并将结果回写到 Redis 缓存中。
               最后使用分词后的问题列表初始化 BM25Okapi 模型。
        """
        # 加载数据
        original_key = "qa_original_questions"
        tokenized_key = "qa_tokenized_questions"
        #从redis中获取原始问题
        self.original_questions = self.redis_client.get_answer(original_key)
        # 从 Redis 获取分词问题
        tokenized_questions = self.redis_client.get_data(tokenized_key)
        # 如果 Redis 中没有数据，从 MySQL 加载
        if not self.original_questions or not tokenized_questions:
            #从 MySQL 获取问题
            self.original_questions = self.mysql_client.fetch_questions()
            if not self.original_questions:
                # 记录无问题警告
                self.logger.warning("未加载到问题")
                return
            # 分词问题
            tokenized_questions = [preprocess_text(q[0]) for q in self.original_questions]
            # 存储原始问题到 Redis
            self.redis_client.set_data(original_key, [(q[0]) for q in self.original_questions])
            # 存储分词问题到 Redis
            self.redis_client.set_data(tokenized_key, tokenized_questions)
        # 设置问题列表
        self.questions = tokenized_questions
        # 初始化 BM25 模型
        self.bm25 = BM25Okapi(self.questions)
        # 记录 BM25 初始化成功
        self.logger.info("BM25 模型初始化完成")

    def _softmax(self, scores):
        """
        对输入分数进行 Softmax 归一化（带数值稳定处理）。

        Args:
            scores (np.ndarray): 原始的 BM25 分数数组。

        Returns:
            np.ndarray: 归一化后的概率分布数组，所有元素之和为 1。
        """
        # 计算 Softmax 分数
        exp_scores = np.exp(scores - np.max(scores))
        # 返回归一化分数
        return exp_scores / exp_scores.sum()

    def search(self ,query, threshold=0.85):
        """
        根据用户查询检索最相似的问题并返回对应答案。

        该方法首先检查 Redis 缓存中是否已有该查询的答案。如果没有，则对查询
        进行分词，计算 BM25 分数并进行 Softmax 归一化。若最高分超过阈值，
        则依次从 Redis 和 MySQL 中查找对应答案，并将结果缓存到 Redis。

        Args:
            query (str): 用户输入的查询文本。
            threshold (float, optional): Softmax 相似度阈值，默认 0.85。
                只有当最高相似度大于等于该值时，才会返回答案。

        Returns:
            Tuple[Optional[str], bool]: 返回一个元组 (answer, need_fallback)。
                - answer: 命中的答案字符串，未命中则为 None。
                - need_fallback: 布尔值。True 表示未找到可靠答案（或发生异常），
                  建议调用其他检索方式（如向量检索）；False 表示
                  正常命中缓存或返回了答案。
        """
        # 搜索查询
        if not query or not isinstance(query, str):
            # 记录无效查询
            self.logger.error("无效查询")
            # 返回 None 和 False
            return None, False
        # 检查 Redis 缓存
        cached_answer = self.redis_client.get_answer(query)
        if cached_answer:
            # 返回缓存答案
            return cached_answer, False
        try:
            # 分词查询
            query_tokens = preprocess_text(query)
            # 计算 BM25 分数
            scores = self.bm25.get_scores(query_tokens)
            # 计算 BM25 分数
            softmax_scores = self._softmax(scores)
            # 获取最高分索引
            best_idx = softmax_scores.argmax()
            # 获取最高分
            best_score = softmax_scores[best_idx]
            # 检查是否超过阈值
            if best_score >= threshold:
                # 获取原始问题
                original_question = self.original_questions[best_idx]
                # 获取答案
                redis_result = self.redis_client.get_answer(original_question)
                # 获取答案
                if redis_result:
                    answer = redis_result
                    logger.info(f'从redis中获取到了问题的答案:{original_question}')
                else:
                    answer = self.mysql_client.fetch_answer(original_question)
                    logger.info(f'从mysql中获取到了问题的答案:{original_question}')
                if answer:
                    # 缓存答案
                    self.redis_client.set_data(f"answer:{query}", answer)
                    # 记录搜索成功
                    self.logger.info(f"搜索成功，Softmax 相似度: {best_score:.3f}")
                    # 返回答案和 False
                    return answer, False
            # 记录无可靠答案
            self.logger.info(f"未找到可靠答案，最高 Softmax 相似度: {best_score:.3f}")
            # 返回 None 和 True
            return None, True
        except Exception as e:
            # 记录搜索失败
            self.logger.error(f"搜索失败: {e}")
            # 返回 None 和 True
            return None, True

if __name__ == '__main__':
    #初始化BM25Search
    bm25 = BM25Search(RedisClient(),MySQLClient())
    #测试search()
    bm25.search("用上下文管理器实现函数运行时间的计算?")



