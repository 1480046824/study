#!/usr/bin/env python
# -*- coding: utf-8 -*-
# @Project : AIAgentDevelop
# @File    : logger.py
# @Author  : 14800
# @Time    : 2026/11/26 10:30
# @Desc    : 用于配置系统的日志记录器.日志记录器将运行信息、警告和错误输出到文件和控制台，便于开发、调试和运维人员监控系统状态
import logging
import os

from base import conf

def setup_logging(log_file=conf.LOG_FILE):
    """配置并返回一个日志记录器，同时输出到文件和控制台。

    该函数确保日志目录存在，并根据传入的日志文件路径创建文件处理器和控制台处理器。
    如果传入的日志器已经存在处理器，则不会重复添加，防止日志重复输出。

    Args:
        log_file (str, optional): 日志文件的完整路径或相对路径。
            如果为 None，则默认从 conf.LOG_FILE 获取。

    Returns:
        logging.Logger: 配置好的名为 "EduRAG" 的日志记录器实例。
    """
    #创建日志目录
    os.makedirs(os.path.dirname(log_file),exist_ok=True)
    #获取日志器
    logger = logging.getLogger("EduRAG")
    #设置日志级别
    logger.setLevel(logging.INFO)
    # 避免重复添加处理器
    if not logger.handlers:
        # 创建文件处理器
        file_handler = logging.FileHandler(log_file, encoding='utf-8')
        # 设置文件处理器级别
        file_handler.setLevel(logging.INFO)
        # 创建控制台处理器
        console_handler = logging.StreamHandler()
        # 设置控制台处理器级别
        console_handler.setLevel(logging.INFO)
        # 设置日志格式
        formatter = logging.Formatter('%(asctime)s - %(name)s - %(levelname)s - %(message)s')
        # 为文件处理器设置格式
        file_handler.setFormatter(formatter)
        # 为控制台处理器设置格式
        console_handler.setFormatter(formatter)
        # 添加文件处理器
        logger.addHandler(file_handler)
        # 添加控制台处理器
        logger.addHandler(console_handler)
        # 返回日志器
    return logger

# 初始化日志器
logger = setup_logging()

if __name__ == '__main__':
    logger.debug("这是一条调试信息")
    logger.info("这是一条普通信息")