"""
utils脚本主要实现了train.txt相关数据读取加载切分，以及DataSet、DataLoader的构建，最终输出符合模型需求的数据格式。
"""
import os

from config import *

cfg = Config()


def check_files(*file_paths):
    """
    批量检查传入的文件或目录路径。
    - 如果缺失的是【目录】，自动创建。
    - 如果缺失的是【文件】，自动创建其父目录，并抛出 FileNotFoundError 异常。

    Args:
        *file_paths (str): 需要检查的文件或目录路径。

    Raises:
        FileNotFoundError: 当发现核心数据文件缺失时触发。
    """
    print("开始校验路径...")
    missing_files = []  # 收集缺失的文件

    for path in file_paths:
        if not os.path.exists(path):
            # 判断是否有后缀，有后缀视为文件，无后缀视为目录
            if os.path.splitext(path)[1]:
                # 1. 是文件：先尝试修复父目录
                parent_dir = os.path.dirname(path)
                if parent_dir and not os.path.exists(parent_dir):
                    os.makedirs(parent_dir)
                # 2. 记录缺失的文件
                missing_files.append(path)
            else:
                # 3. 是目录：直接自动创建
                os.makedirs(path)
                print(f" -> 已自动创建缺失的目录: {path}")

    # 如果存在缺失的文件，直接抛出异常！
    if missing_files:
        error_msg = "发现缺失的关键文件，程序终止。请检查以下路径：\n" + "\n".join([f" - {f}" for f in missing_files])
        raise FileNotFoundError(error_msg)

    print("所有文件校验通过，均存在！")