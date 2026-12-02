#!/usr/bin/env python
# -*- coding: utf-8 -*-
# @Project : AIAgentDevelop
# @File    : vector_store.py
# @Author  : 14800
# @Time    : 2026/11/28 10:47
# @Desc    : 封装了与Milvus向量数据库的交互逻辑。它负责将文档转化为向量存储到数据库中，并提供高效的混合检索功能。通过结合BGE-M3嵌入模型和重排序机制，该模块确保系统能够快速检索到与用户查询最相关的文档
import hashlib

import torch
from pymilvus import MilvusClient, DataType, connections, AnnSearchRequest, WeightedRanker
from pymilvus.orm import db
from sentence_transformers import CrossEncoder

from base import logger, conf
from milvus_model.hybrid import BGEM3EmbeddingFunction

from core.document_processor import process_documents
from langchain_core.documents import Document

class VectorStore:
    def __init__(self, collection_name=conf.MILVUS_COLLECTION_NAME,
                 host=conf.MILVUS_HOST,
                 port=conf.MILVUS_PORT,
                 database=conf.MILVUS_DATABASE_NAME):
        """
       初始化向量存储与检索模块。

       该方法会自动检查并创建指定的 Milvus 数据库，连接 Milvus 客户端，加载 BGE-M3 嵌入模型和
       BGE-Reranker 重排序模型，并自动处理集合的创建或加载（包含稠密向量与稀疏向量的索引配置）。

       Args:
           collection_name (str, optional): Milvus 集合名称，默认从配置文件获取。
           host (str, optional): Milvus 主机地址，默认从配置文件获取。
           port (str, optional): Milvus 端口号，默认从配置文件获取。
           database (str, optional): Milvus 数据库名称，默认从配置文件获取。
        """
        # 初始化日志
        self.logger = logger
        # 设置 Milvus 集合名称
        self.collection_name = collection_name
        # 设置 Milvus 主机地址
        self.host = host
        # 设置 Milvus 端口号
        self.port = port
        # 设置 Milvus 数据库名称
        self.database = database
        # 判断milvus数据库是否存在，如果不存在则自动创建
        self._ensure_database_exists()
        # 初始化 Milvus 客户端，连接到指定主机和数据库
        self.client = MilvusClient(uri=f"http://{self.host}:{self.port}", db_name=self.database)
        # 设备配置, 自动选择训练设备, 如果GPU可用就使用GPU, 否则使用CPU
        device = 'cuda' if torch.cuda.is_available() else 'cpu'
        # 初始化 BGE-Reranker 模型，用于重排序检索结果
        self.reranker = CrossEncoder(conf.RERANK_MODEL_PATH, device=device)
        # 初始化 BGE-M3 嵌入函数，使用 CPU 设备，不启用 FP16
        # BGEM3EmbeddingFunction 是专门为 BGE-M3 模型封装的一个高级 API。当你初始化 BGEM3EmbeddingFunction 时，它在底层做了以下工作：
        #   - 自动加载分词器：它会读取你传入的 model_name_or_path 路径，自动去文件夹里找 tokenizer_config.json 等文件，加载对应的分词器。
        #   - 自动加载模型：加载 BGE-M3 的权重到指定的 device（GPU 或 CPU）。
        #   - 自动处理设备/精度：比如你设置了 use_f16=False
        self.embedding_function = BGEM3EmbeddingFunction(
            model_name_or_path=conf.BGE_M3_MODEL_PATH,
            use_f16=False,
            device=device
        )
        # 获取稠密向量的维度
        self.dense_dim = self.embedding_function.dim["dense"]
        # 调用方法创建或加载 Milvus 集合
        self._create_or_load_collection()

    # 检查指定的数据库是否存在，如果不存在则自动创建
    def _ensure_database_exists(self):
        try:
            # 先连接到默认库（不指定 db_name）
            connections.connect(alias="default", host=self.host, port=self.port)

            # 检查目标库是否存在
            if self.database not in db.list_database():
                db.create_database(self.database)
                self.logger.info(f"milvus数据库 {self.database} 创建成功！")
            else:
                self.logger.info(f"milvus数据库 {self.database} 已存在，准备连接。")

        except Exception as e:
            self.logger.error(f"检查或创建数据库时出错: {e}")
            raise
        finally:
            # 无论成功还是失败，都要断开临时连接（释放资源）
            connections.disconnect("default")

    # 检查指定集合是否已存在
    def _create_or_load_collection(self):
        if not self.client.has_collection(self.collection_name):
            # 创建集合 Schema，禁用自动 ID，启用动态字段
            schema = self.client.create_schema(auto_id=False, enable_dynamic_field=True)
            # 添加 ID 字段，作为主键，VARCHAR 类型，最大长度 100
            schema.add_field(field_name="id", datatype=DataType.VARCHAR, is_primary=True, max_length=100)
            # 添加文本字段，VARCHAR 类型，最大长度 65535
            schema.add_field(field_name="text", datatype=DataType.VARCHAR, max_length=65535)
            # 添加稠密向量字段，FLOAT_VECTOR 类型，维度由嵌入函数指定
            schema.add_field(field_name="dense_vector", datatype=DataType.FLOAT_VECTOR, dim=self.dense_dim)
            # 添加稀疏向量字段，SPARSE_FLOAT_VECTOR 类型
            schema.add_field(field_name="sparse_vector", datatype=DataType.SPARSE_FLOAT_VECTOR)
            # 添加父块 ID 字段，VARCHAR 类型，最大长度 100
            schema.add_field(field_name="parent_id", datatype=DataType.VARCHAR, max_length=100)
            # 添加父块内容字段，VARCHAR 类型，最大长度 65535
            schema.add_field(field_name="parent_content", datatype=DataType.VARCHAR, max_length=65535)
            # 添加学科类别字段，VARCHAR 类型，最大长度 50
            schema.add_field(field_name="source", datatype=DataType.VARCHAR, max_length=50)
            # 添加时间戳字段，VARCHAR 类型，最大长度 50
            schema.add_field(field_name="timestamp", datatype=DataType.VARCHAR, max_length=50)

            # 创建索引参数对象
            index_params = self.client.prepare_index_params()
            # 为稠密向量字段添加 IVF_FLAT 索引，度量类型为内积 (IP)
            index_params.add_index(
                field_name="dense_vector",
                index_name="dense_index",
                index_type="IVF_FLAT",
                metric_type="IP",
                params={"nlist": 128}
            )
            # 为稀疏向量字段添加 SPARSE_INVERTED_INDEX 索引，度量类型为内积 (IP)
            # SPARSE_INVERTED_INDEX 专门针对稀疏向量的倒排索引,只为向量中的非零维度建立映射，极大节省内存并加速检索
            # drop_ratio_build=0.2 表示在【建立索引】阶段，丢弃每个稀疏向量中数值最小的 20% 的维度,剔除贡献微乎其微的噪声数据，大幅减小索引体积，提升构建和检索速度，属于精度与效率的权
            index_params.add_index(
                field_name="sparse_vector",
                index_name="sparse_index",
                index_type="SPARSE_INVERTED_INDEX",
                metric_type="IP",
                params={"drop_ratio_build": 0.2}
            )

            # 创建 Milvus 集合，应用定义的 Schema 和索引参数
            self.client.create_collection(collection_name=self.collection_name, schema=schema,
                                          index_params=index_params)
            # 记录创建集合的日志
            self.logger.info(f"milvus数据库 {self.database} 已创建集合 {self.collection_name}")
        # 如果集合已存在
        else:
            # 记录加载集合的日志
            self.logger.info(f"milvus数据库 {self.database} 已加载集合 {self.collection_name}")
        # 将集合加载到内存，确保可立即查询
        self.client.load_collection(self.collection_name)

    def add_documents(self, documents):
        """
       将分块后的文档转换为向量并存储到 Milvus 集合中。

       该方法会提取文档的文本内容，利用 BGE-M3 模型生成稠密向量（Dense）和稀疏向量（Sparse），
       并使用 MD5 哈希作为文档唯一主键。最终采用 `upsert` 操作写入 Milvus，若 ID 重复则覆盖原数据。

       Args:
           documents (List[Document]): LangChain 的 Document 对象列表，必须包含 `parent_id` 和 `parent_content` 元数据。

       Returns:
           None: 该方法没有返回值。
        """
        # 提取所有文档的内容列表
        texts = [doc.page_content for doc in documents]
        # 使用 BGE-M3 嵌入函数生成文档的嵌入
        embeddings = self.embedding_function(texts)
        # 初始化存储数据列表
        data = []
        # 遍历每个文档，带上索引 i
        for i, doc in enumerate(documents):
            # 生成文档ID（使用MD5 哈希值保证唯一性）
            text_hash = hashlib.md5(doc.page_content.encode("UTF-8")).hexdigest()
            # 初始化稀疏向量字典
            sparse_vector = {}
            # 获取第 i 行的稀疏向量数据
            row = embeddings['sparse'][[i], :]
            # 获取稀疏向量的非零值索引
            indices = row.indices
            # 获取稀疏向量的非零值
            values = row.data
            # 将索引和值配对，填充稀疏向量字典
            for idx, value in zip(indices, values):
                sparse_vector[idx] = value
            # 创建数据字典，包含所有字段
            data.append({
                "id": text_hash,
                "text": doc.page_content,
                "dense_vector": embeddings["dense"][i],
                "sparse_vector": sparse_vector,
                "parent_id": doc.metadata["parent_id"],
                "parent_content": doc.metadata["parent_content"],
                "source": doc.metadata.get("source", "unknown"),
                "timestamp": doc.metadata.get("timestamp", "unknown")
            })
        if data:
            # 使用 upsert 操作插入数据，覆盖重复 ID
            self.client.upsert(collection_name=self.collection_name, data=data)
            # 记录插入或更新的文档数量日志
            self.logger.info(f"milvus数据库 {self.database}-{self.collection_name} 已插入或更新 {len(data)} 个文档")

    def hybrid_search_with_rerank(self, query, k=conf.RETRIEVAL_K,m =conf.CANDIDATE_M, source_filter=None):
        """
        执行混合检索（稠密+稀疏）并利用 BGE-Reranker 进行二次重排序。

        首先利用 BGE-M3 将查询文本转化为稠密向量和稀疏向量。然后在 Milvus 中并发执行
        基于内积的稠密检索和稀疏检索，通过 WeightedRanker 进行初步加权融合。接着提取命中的子块
        对应的去重父文档，最后调用 BGE-Reranker 模型对父文档进行精排，返回得分最高的候选集。

        Args:
            query (str): 用户输入的查询文本。
            k (int, optional): 粗排阶段返回的候选数量，默认从配置文件获取 (RETRIEVAL_K)。
            m (int, optional): 重排阶段返回的候选数量，默认从配置文件获取 (RETRIEVAL_M)。
            source_filter (str, optional): 按学科类别（source 字段）进行过滤的表达式，默认为 None 不过滤。

        Returns:
            List[Document]: 经过重排序和截断后的最终父文档列表，数量由配置文件的 CANDIDATE_M 决定。
        """
        # 使用 BGE-M3 嵌入函数生成查询的嵌入
        query_embedding = self.embedding_function([str(query)])
        # 获取查询的稠密向量
        dense_query_vector = query_embedding["dense"][0]
        # 获取查询的稀疏向量
        sparse_query_vector = {}
        row = query_embedding['sparse'][[0],:]
        indices = row.indices
        values = row.data
        for idx, value in zip(indices, values):
            sparse_query_vector[idx] = value
        # 初始化过滤表达式，默认不过滤
        filter_expr = f"source == '{source_filter}'" if source_filter else ""
        # 创建稠密向量搜索请求
        dense_request = AnnSearchRequest(
            data=[dense_query_vector],
            anns_field="dense_vector",
            param={"metric_type": "IP", "params": {"nprobe": 10}},
            limit=k,
            expr=filter_expr
        )
        # 创建稀疏向量搜索请求
        sparse_request = AnnSearchRequest(
            data=[sparse_query_vector],
            anns_field="sparse_vector",
            param={"metric_type": "IP", "params": {}},
            limit=k,
            expr=filter_expr
        )
        # 创建加权排序器，稀疏向量权重 0.7，稠密向量权重 1.0
        ranker = WeightedRanker(0.7, 1.0)
        # 执行混合搜索，返回Top-k个结果
        results = self.client.hybrid_search(
            collection_name=self.collection_name,
            reqs=[dense_request, sparse_request],
            ranker=ranker, limit=k,
            output_fields=["text", "parent_id", "parent_content", "source","timestamp"]
        )[0]
        # 将搜索结果转换为 Document 对象列表
        sub_chunks = [self._doc_from_hit(hit["entity"]) for hit in results]
        print(f'sub_chunks-->{len(sub_chunks)}')
        # 从子块中提取去重的父文档
        parent_docs = self._get_unique_parent_docs(sub_chunks)
        # 如果只有1个文档，直接返回跳过重排序
        if len(parent_docs) < 2:
            return parent_docs[:m]
        # 如果有父文档，进行重排序
        if parent_docs:
            # 创建查询与文档内容的配对列表
            pairs = [[query, doc.page_content] for doc in parent_docs]
            # 使用 BGE-Reranker 计算每个配对的得分
            scores = self.reranker.predict(pairs)
            # 根据得分从高到低排序文档
            ranked_parent_docs = [doc for _, doc in sorted(zip(scores, parent_docs), reverse=True)]
        # 如果没有父文档，返回空列表
        else:
            ranked_parent_docs = []
        # 返回前 m 个重排序后的文档
        return ranked_parent_docs[:m]


    # 定义私有方法，从 Milvus 查询结果创建 Document 对象
    def _doc_from_hit(self, hit):
        # 创建并返回 Document 对象，填充内容和元数据
        return Document(
            page_content=hit.get("text"),
            metadata={
                "parent_id": hit.get("parent_id"),
                "parent_content": hit.get("parent_content"),
                "source": hit.get("source"),
                "timestamp": hit.get("timestamp")
            }
        )

    # 定义私有方法，从子块中提取去重的父文档
    def _get_unique_parent_docs(self, sub_chunks):
        # 初始化集合，用于存储已处理的父块内容（去重）
        parent_contents = set()
        # 初始化列表，用于存储唯一父文档
        unique_docs = []
        # 遍历所有子块
        for chunk in sub_chunks:
            # 获取子块的父块内容，默认为子块内容
            parent_content = chunk.metadata.get("parent_content", chunk.page_content)
            # 检查父块内容是否非空且未重复
            if parent_content and parent_content not in parent_contents:
                # 创建新的 Document 对象，包含父块内容和元数据
                unique_docs.append(Document(page_content=parent_content, metadata=chunk.metadata))
                # 将父块内容添加到去重集合
                parent_contents.add(parent_content)
        # 返回去重后的父文档列表
        return unique_docs


if __name__ == '__main__':
    # 初始化milvus
    client = VectorStore()
    # # 测试add_documents(）
    # client.add_documents(process_documents('../data/ai_data'))
    #测试hybrid_search_with_rerank()
    print(client.hybrid_search_with_rerank("如何创建线程安全的单例对象"))
