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

# 6. 导入自定义模块.
from config import Config     # 导入配置解析类, 用于: 读取项目配置.
#实例化单例的 Config 对象
conf = Config()
from logger import logger       # 导入初始化好的日志实例, 用于项目日志记录.



