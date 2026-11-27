#!/usr/bin/env python
# -*- coding: utf-8 -*-
# @Project : AIAgentDevelop
# @File    : preprocess.py
# @Author  : 14800
# @Time    : 2026/11/27 10:35
# @Desc    : 基于 jieba 分词库实现文本预处理的模块。该模块将输入文本转换为小写并进行分词，返回分词结果，支持日志记录以监控处理状态
import jieba

from base import logger


def preprocess_text(text):
    """
    对输入的文本进行预处理，包括转换为小写和中文分词。

    该方法使用 jieba 库对文本进行精确模式分词，并统一转换为小写，
    以便后续的检索或匹配。如果传入的文本不是字符串（如 None），
    会捕获 AttributeError 并返回空列表，保证程序不会崩溃。

    Args:
        text (str): 需要预处理的原始文本。

    Returns:
        List[str]: 分词后的词语列表。如果发生异常或输入无效，返回空列表 `[]`。

    Raises:
        AttributeError: 内部已捕获该异常并记录日志，不会向外抛出。
    """
    #预处理文本
    logger.info("开始预处理文本")
    try:
        # 分词并转换为小写
        return jieba.lcut(text.lower())
    except AttributeError as e:
        # 记录预处理失败
        logger.error(f"文本预处理失败: {e}")
        # 返回空列表
        return []
