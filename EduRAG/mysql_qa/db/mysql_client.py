#!/usr/bin/env python
# -*- coding: utf-8 -*-
# @Project : AIAgentDevelop
# @File    : mysql_client.py
# @Author  : 14800
# @Time    : 2026/11/26 11:34
# @Desc    : 通过读取配置文件连接数据库，支持创建表、从 CSV 文件插入数据、查询问题和答案，以及安全关闭连接。所有操作均通过日志记录，便于调试和监控系统状态
import pandas as pd
import pymysql

from base import conf,logger

class MySQLClient:
    def __init__(self):
        #初始化日志
        self.logger = logger
        try:
            # 连接 MySQL 数据库
            self.connection = pymysql.connect(
                host = conf.MYSQL_HOST,
                user = conf.MYSQL_USER,
                password = conf.MYSQL_PASSWORD,
                database = conf.MYSQL_DATABASE
            )
            #创建游标
            self.cursor = self.connection.cursor()
            # # 记录连接成功
            self.logger.info("MySQL 连接成功")
        except pymysql.MySQLError as e:
            # 记录连接失败
            self.logger.error(f"MySQL 连接失败: {e}")
            raise

    def create_table(self):
        create_table_query = '''
                CREATE TABLE IF NOT EXISTS jpkb (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    subject_name VARCHAR(20),
                    question VARCHAR(1000),
                    answer VARCHAR(1000))
                '''
        try:
            self.cursor.execute(create_table_query)
            self.connection.commit()
            self.logger.info("jpkb表创建成功")
        except pymysql.MySQLError as e:
            self.logger.error(f"jpkb表创建失败：{e}")
            raise

    def insert_data(self,csv_path):
        """
        通过加载指定 csv_path 路径的数据，批量插入到数据库的 jpkb 表中

        Args:
            csv_path (str): 待读取的 CSV 文件路径（建议使用绝对路径或正确的相对路径）

        Returns:
            None: 该方法不返回任何数据。

        Raises:
            FileNotFoundError: 当指定的 csv_path 文件不存在时抛出。
            pandas.errors.EmptyDataError: 当 CSV 文件为空时抛出。
            KeyError: 当 CSV 文件缺少 '学科名称'、'问题' 或 '答案' 列时抛出。
            Exception: 数据库连接异常、SQL 执行错误等其他意外情况。
        """
        try:
            #加载数据
            data = pd.read_csv(csv_path)
            # for index, row in data.iterrows():
            #     insert_query = "INSERT INTO jpkb (subject_name, question, answer) VALUES (%s, %s, %s)"
            #     self.cursor.execute(insert_query, (row['学科名称'], row['问题'], row['答案']))
            # self.connection.commit()
            #批量插入
            insert_query = "INSERT INTO jpkb (subject_name, question, answer) VALUES (%s, %s, %s)"
            data_list = [(row['学科名称'], row['问题'], row['答案']) for _, row in data.iterrows()]
            self.cursor.executemany(insert_query, data_list)
            self.connection.commit()
            # 记录数据插入成功
            self.logger.info("数据插入成功")
        except Exception as e:
            self.logger.error(f"数据插入失败: {e}")
            self.connection.rollback()
            raise

    def fetch_questions(self):
        """
        从 jpkb 表中查询并获取所有的 question（问题）字段

        Returns:
            List[Tuple[str]]: 包含查询结果的列表。列表中的每一个元素是一个元组，
                例如：`[('问题1',), ('问题2',), ...]`。如果查询失败或表为空，
                则返回空列表 `[]`。

        Raises:
            pymysql.MySQLError: 内部已捕获该异常并记录日志，不会向外抛出。
        """
        try:
            # 执行查询
            self.cursor.execute("SELECT question FROM jpkb")
            # 获取结果
            results = self.cursor.fetchall()
            # 记录获取成功
            self.logger.info("成功获取问题")
            # 返回结果
            return results
        except pymysql.MySQLError as e:
            # 记录查询失败
            self.logger.error(f"查询失败: {e}")
            # 返回空列表
            return []

    def fetch_answer(self, question):
        """
         根据给定的问题（question）从 jpkb 表中查询并返回对应的答案（answer）
        Args:
            question: 需要查询答案的问题文本

        Returns:
            Optional[str]: 查询到的答案字符串。若未找到记录或发生异常，返回 None。

        Raises:
            pymysql.MySQLError: 内部已捕获该异常并记录日志，不会向外抛出。
        """
        try:
            # 执行查询
            self.cursor.execute("SELECT answer FROM jpkb WHERE question=%s", (question,))
            # 获取结果
            result = self.cursor.fetchone()
            # 返回答案或 None
            return result[0] if result else None
        except pymysql.MySQLError as e:
            # 记录答案获取失败
            self.logger.error(f"答案获取失败: {e}")
            # 返回 None
            return None

    def close(self):
        # 关闭数据库连接
        try:
            # 关闭连接
            self.connection.close()
            # 记录关闭成功
            self.logger.info("MySQL 连接已关闭")
        except pymysql.MySQLError as e:
            # 记录关闭失败
            self.logger.error(f"关闭连接失败: {e}")

if __name__ == '__main__':
    sql_client = None
    try:
        # 初始化mysql
        sql_client = MySQLClient()
        #测试create_table()、insert_data()、fetch_questions()、fetch_answer()
        sql_client.create_table()
        sql_client.insert_data("../data/JP学科知识问答.csv")
        print(sql_client.fetch_questions())
        print(sql_client.fetch_answer("用上下文管理器实现函数运行时间的计算?"))
    finally:
        if sql_client:
            #关闭mysql临链接
            sql_client.close()
