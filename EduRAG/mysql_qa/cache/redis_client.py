#!/usr/bin/env python
# -*- coding: utf-8 -*-
# @Project : AIAgentDevelop
# @File    : redis_client.py
# @Author  : 14800
# @Time    : 2026/11/26 20:46
# @Desc    : 通过配置文件连接 Redis，支持键值对存储与查询（使用 JSON 序列化）、答案缓存查询，并记录操作日志，便于调试和监控
import json

import redis

from base import logger,conf

class RedisClient:
    def __init__(self):
        # 初始化日志
        self.logger = logger
        try:
            #连接 Redis
            self.client = redis.StrictRedis(
                host=conf.REDIS_HOST,
                port=conf.REDIS_PORT,
                password=conf.REDIS_PASSWORD,
                db=conf.REDIS_DB,
                decode_responses=True)
            # 记录连接成功
            self.logger.info("redis连接成功")
        except redis.RedisError as e:
            # 记录连接失败
            self.logger.error(f"redis连接失败:{e}")
            raise

    def set_data(self, key, value):
        """
        将指定的键值对存储到 Redis 中。

        Args:
            key (str): 存储在 Redis 中的键名。
            value (Any): 需要存储的值。可以是任意可被 JSON 序列化的 Python 对象
                （如 dict、list、str、int 等）。

        Returns:
            None: 该方法没有返回值。

        Raises:
            redis.RedisError: 内部已捕获该异常并记录日志，不会向外抛出。
        """
        try:
            #存储JSON数据
            self.client.set(key, json.dumps(value))
            #记录存储成功
            self.logger.info(f"存储数据到 Redis成功: {key}")
        except redis.RedisError as e:
            #记录存储失败
            self.logger.error(f"存储数据到 Redis失败：{e},")

    def get_data(self, key):
        # 从 Redis 获取数据
        try:
            # 获取数据
            data = self.client.get(key)
            # 返回解析后的 JSON 数据或 None
            return json.loads(data) if data else None
        except redis.RedisError as e:
            # 记录获取失败
            self.logger.error(f"Redis 获取失败: {e}")
            # 返回 None
            return None

    def get_answer(self, query):
        """
        根据查询内容（query）从 Redis 缓存中获取对应的答案。

        Args:
            query (str): 查询内容，用于拼接 Redis 的键名。

        Returns:
            Optional[str]: 缓存中存在的答案字符串。如果未找到缓存或发生异常，返回 None。

        Raises:
            redis.RedisError: 内部已捕获该异常并记录日志，不会向外抛出。
        """
        try:
            # 从 Redis 获取答案
            answer = self.client.get(f"answer:{query}")
            if answer:
                # 记录获取成功
                self.logger.info(f"从 Redis 获取答案: {query}")
                # 返回答案
                return json.loads(answer)
            # 返回 None
            return None
        except (redis.RedisError,json.JSONDecodeError, TypeError) as e:
            # 记录查询失败
            self.logger.error(f"Redis 查询失败: {e}")
            # 返回 None
            return None


if __name__ == '__main__':
    #创建redis客户端
    client = RedisClient()

    # 示例数据
    key = "user"
    value = {"name": "Alice", "age": 25}
    # 测试get_answer方法
    client.set_data(f"answer:{key}",value)
    print(f"get_answer:{client.get_answer("user")}")
    # 测试get_data方法
    print(f"get_data:{client.get_data("answer:user")}")
    #  获取Redis中所有的键.
    print(client.client.keys("*"))



