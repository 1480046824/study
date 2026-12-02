
import os
import sys

#获取当前模块路径
module_dirname = os.path.dirname(os.path.abspath(__file__))
#获取项目根目录
root_dirname = os.path.dirname(module_dirname)
#将当前模块路径加入环境变量
if  module_dirname not in sys.path:
    sys.path.insert(0,module_dirname)
# 将当项目根目录加入环境变量
if  root_dirname not in sys.path:
    sys.path.insert(0,root_dirname)

#导入自定义模块


