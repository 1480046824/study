#!/usr/bin/env python
# -*- coding: utf-8 -*-
# @Project : AIAgentDevelop
# @File    : rag_system.py
# @Author  : 14800
# @Time    : 2026/12/1 10:20
# @Desc    : 通过查询分类选择处理路径，利用检索策略优化文档检索，并结合上下文生成最终答案
import time

from base import logger, conf
from core import QueryClassifier, StrategySelector, VectorStore, RAGPrompts


class RAGSystem:
    def __init__(self, vector_store, llm):
        # 初始化日志对象
        self.logger = logger
        # 初始化向量存储器
        self.vector_store = vector_store
        # 设置大语言模型调用函数
        self.llm = llm
        # 初始化查询分类器（意图识别）
        self.query_classifier = QueryClassifier()
        # 初始化策略选择器
        self.strategy_selector = StrategySelector()
        # 获取 RAG 提示模板
        self.rag_prompt = RAGPrompts.rag_prompt()

    # 定义私有方法，使用假设文档进行检索（HyDE）
    def _retrieve_with_hyde(self, query):
        self.logger.info(f"使用 HyDE 策略进行检索 (查询: '{query}')")
        # 获取假设问题生成的 Prompt 模板
        hyde_prompt_template = RAGPrompts.hyde_prompt()
        try:
            # 调用大语言模型生成假设答案
            hypo_answer = self.llm(hyde_prompt_template.format(query)).strip()
            self.logger.info(f"HyDE 生成的假设答案: '{hypo_answer}'")
            #   使用假设答案进行检索，并返回检索结果
            return self.vector_store.hybrid_search_with_rerank(hypo_answer)
        except Exception as e:
            self.logger.error(f"HyDE 策略执行失败: {e}")
            return []

    #   定义私有方法，使用子查询进行检索
    def _retrieve_with_subqueries(self, query):
        self.logger.info(f"使用 子查询 策略进行检索 (查询: '{query}')")
        # 获取子查询生成的 Prompt 模板
        subquery_prompt_template = RAGPrompts.subquery_prompt()
        try:
            # 调用大语言模型生成子查询列表
            subqueries_text = self.llm(subquery_prompt_template.format(query=query)).strip()
            subqueries = [q.strip() for q in subqueries_text.split("\n") if q.strip()]
            self.logger.info(f"生成的子查询: {subqueries}")
            if not subqueries:
                self.logger.warning("未能生成有效的子查询")
                return []
            #   初始化空列表，用于存储所有子查询的检索结果
            all_docs = []
            #   遍历每个子查询
            for sub_q in subqueries:
                #   使用子查询进行检索，并将结果添加到列表中
                #   这里对每个子查询都执行了 hybrid search + rerank，开销可能较大
                docs = self.vector_store.hybrid_search_with_rerank(sub_q)
                all_docs.extend(docs)
                self.logger.info(f"子查询 '{sub_q}' 检索到 {len(docs)} 个文档")
            #   对所有检索结果进行去重 (基于对象内存地址，如果 Document 内容相同但对象不同则无法去重)
            #   更可靠的去重方式是基于文档内容或 ID
            unique_docs_dict = {doc.page_content: doc for doc in all_docs}  # 基于内容去重
            unique_docs = list(unique_docs_dict.values())

            self.logger.info(f"所有子查询共检索到 {len(all_docs)} 个文档, 去重后剩 {len(unique_docs)} 个")
            #   返回去重后的文档，限制数量 (是否需要在此处限制? retrieve_and_merge 末尾会限制)
            # return unique_docs[: Config.CANDIDATE_M]
            return unique_docs  # 返回所有唯一文档，让 retrieve_and_merge 处理数量
        except Exception as e:
            self.logger.error(f"子查询 策略执行失败: {e}")
            return []

    #   定义私有方法，使用回溯问题进行检索
    def _retrieve_with_backtracking(self, query):
        self.logger.info(f"使用 回溯问题 策略进行检索 (查询: '{query}')")
        # 获取回溯问题查询生成的 Prompt 模板
        backtracking_prompt_template = RAGPrompts.backtracking_prompt()
        try:
            # 调用大语言模型生成回溯查询查询列表
            simplified_query = self.llm(backtracking_prompt_template.format(query=query)).strip()
            self.logger.info(f"生成的回溯问题: '{simplified_query}'")
            #   使用回溯问题进行检索，并返回检索结果
            return self.vector_store.hybrid_search_with_rerank(
                simplified_query, k=conf.RETRIEVAL_K  # 使用 K
            )
        except Exception as e:
            self.logger.error(f"回溯问题 策略执行失败: {e}")
            return []

    def retrieve_and_merge(self, query, source_filter=None, strategy=None):
        """
        根据查询和指定的检索策略执行文档检索，并返回合并后的文档列表。

        Args:
            query (str): 用户输入的查询文本。
            source_filter (str, optional): 按学科类别过滤的表达式，默认为 None（不过滤）。
            strategy (str, optional): 指定检索策略。若为 None，则自动调用 StrategySelector 进行选择。

        Returns:
            List[Document]: 经过检索、混合重排后得到的父文档列表。
        """
        #   如果未指定检索策略，则使用策略选择器选择
        if not strategy:
            strategy = self.strategy_selector.select_strategy(query)
        #   根据检索策略选择不同的检索方式
        ranked_sub_chunks = []  # 初始化
        if strategy == "回溯问题检索":
            ranked_sub_chunks = self._retrieve_with_backtracking(query)
        elif strategy == "子查询检索":
            ranked_sub_chunks = self._retrieve_with_subqueries(query)
        elif strategy == "假设问题检索":
            ranked_sub_chunks = self._retrieve_with_hyde(query)
        else:
            #   默认或“直接检索”
            self.logger.info(f"使用直接检索策略 (查询: '{query}')")
            ranked_sub_chunks = self.vector_store.hybrid_search_with_rerank(
                query, k=conf.RETRIEVAL_K, source_filter=source_filter
            )
        self.logger.info(f"策略 '{strategy}' 检索到 {len(ranked_sub_chunks)} 个文档作为上下文")
        return ranked_sub_chunks

    def generate_answer(self, query, source_filter=None, history=None):
        """
       根据用户查询生成最终答案的核心入口方法。

       首先通过 BERT 分类器识别查询类型。对于“通用知识”，直接调用 LLM；
       对于“专业咨询”，自动选择检索策略，执行向量检索，构建 Prompt 后调用 LLM 生成答案。

       Args:
           query (str): 用户输入的查询文本。
           source_filter (str, optional): 按学科类别过滤的表达式，默认为 None。

       Returns:
           str: 大模型生成的最终答案文本。
       """
        #   记录查询开始时间
        start_time = time.time()
        self.logger.info(f"开始处理查询: '{query}', 学科过滤: {source_filter}")

        # 验证并处理对话历史, 确保格式正确, 只保留最近5轮
        if history is not None and not isinstance(history, list):
            logger.warning(f"无效的历史格式: {type(history)}，忽略历史")
            history = []
        elif history:
            history = history[-5:]  # 限制最多5轮 -> 即: 限制历史长度, 避免上下文过程.
            for h in history:
                if not (isinstance(h, dict) and "question" in h and "answer" in h):
                    logger.warning(f"无效的历史条目: {h}，忽略历史")
                    history = []
                    break
        # 构造历史上下文, 格式化历史记录为字符串.
        history_context = ""
        if history:
            history_context = "\n".join(
                [f"Q: {h['question']}\nA: {h['answer']}" for h in history]
            )
            logger.info(f"使用对话历史: {history_context[:100]}...")

        #   判断查询类型
        query_category = self.query_classifier.predict_category(query)
        self.logger.info(f"查询分类结果：{query_category} (查询: '{query}')")

        #   如果查询属于“通用知识”类别，则直接使用 LLM 回答
        if query_category == "通用知识":
            self.logger.info("查询为通用知识，直接调用 LLM")
            prompt_input = self.rag_prompt.format(
                context="", question=query, history="", phone=conf.CUSTOMER_SERVICE_PHONE
            )  # 不使用上下文
            try:
                answer = self.llm(prompt_input)
            except Exception as e:
                self.logger.error(f"直接调用 LLM 失败: {e}")
                answer = f"抱歉，处理您的通用知识问题时出错。请联系人工客服：{conf.CUSTOMER_SERVICE_PHONE}"
            processing_time = time.time() - start_time
            self.logger.info(
                f"通用知识查询处理完成 (耗时: {processing_time:.2f}s, 查询: '{query}')"
            )
            return answer

        #   否则，进行 RAG 检索并生成答案
        self.logger.info("查询为专业咨询，执行 RAG 流程")
        #   选择检索策略
        strategy = self.strategy_selector.select_strategy(query)

        #   检索相关文档
        context_docs = self.retrieve_and_merge(
            query, source_filter=source_filter, strategy=strategy
        )  # 传递 strategy

        #   准备上下文
        if context_docs:
            context = "\n\n".join([doc.page_content for doc in context_docs])  # 使用换行符分隔文档
            self.logger.info(f"构建上下文完成，包含 {len(context_docs)} 个文档块")
            self.logger.debug(f"上下文内容:\n{context[:500]}...")  # Debug 日志可以打印部分上下文
        else:
            context = ""
            self.logger.info("未检索到相关文档，上下文为空")

        #   构造 Prompt，调用大语言模型生成答案
        prompt_input = self.rag_prompt.format(
            context=context, question=query, phone=conf.CUSTOMER_SERVICE_PHONE, history=history_context,
        )
        self.logger.debug(f"最终生成的 Prompt:\n{prompt_input}")  # Debug 日志

        try:
            answer = self.llm(prompt_input)
        except Exception as e:
            self.logger.error(f"调用 LLM 生成最终答案失败: {e}")
            answer = f"抱歉，处理您的专业咨询问题时出错。请联系人工客服：{conf.CUSTOMER_SERVICE_PHONE}"

        #   记录查询处理完成的日志
        processing_time = time.time() - start_time
        self.logger.info(f"查询处理完成 (耗时: {processing_time:.2f}s, 查询: '{query}')")
        return answer


if __name__ == '__main__':
    # 初始化RAGSystem对象
    rag_system = RAGSystem(VectorStore(), StrategySelector().call_dashscope)
    # 测试generate_answer()
    print(rag_system.generate_answer("AI课程的学习需要什么基础？"))
