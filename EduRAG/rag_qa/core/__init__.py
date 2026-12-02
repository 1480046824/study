#!/usr/bin/env python
# -*- coding: utf-8 -*-
# @Project : AIAgentDevelop
# @File    : __init__.py
# @Author  : 14800
# @Time    : 2026/12/1 10:27
# @Desc    :
import os
import sys

#获取当前文件所在目录的绝对路径
module_dir = os.path.dirname(os.path.abspath(__file__))
# 获取项目根目录的绝对路径.
project_root = os.path.dirname(module_dir)
#将模块目录加入系统路径,若模块目录不再sys.path中, 插入到列表首位.确保优先加载项目根目录下的文件, 避免: 同名模块冲突.
if module_dir not in sys.path:
    sys.path.insert(0, module_dir)
#将项目根目录加入系统路径,如果项目根目录不再sys.path中, 插入到列表首位. 确保优先加载项目根目录下的文件, 避免: 同名模块冲突.
if project_root not in sys.path:
    sys.path.insert(0, project_root)

# 条件导入各个文档加载器，允许在缺少依赖时继续运行
from .query_classifier import QueryClassifier
from .strategy_selector import StrategySelector
from .vector_store import VectorStore
from .prompts import RAGPrompts
from .rag_system import RAGSystem



