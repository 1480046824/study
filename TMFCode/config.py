"""
投满分文本多分类: 配置类

在我们进入数据分析或者模型构建，通常我们会先实现一个配置文件config.py，方便我们对一些文件数据路径管理。这种方式在实际的生产环境中，非常常见，而不是直接将路径硬编码到我们的代码中。所以当我们拿到项目时候，先查看配置文件，并切换为自己对应的路径。

目的：方便我们的管理以及维护。

"""
class Config(object):
    def __init__(self):
        #原始数据路径
        self.train_datapath = './data/train.txt'
        self.test_datapath = './data/test.txt'
        self.dev_datapath = './data/dev.txt'
        self.stop_words_path = './data/stopwords.txt'
        self.class_datapath = r'./data/class.txt'

        #预处理数据路径
        self.process_train_datapath = './data/final_data/process_train.txt'
        self.process_test_datapath = './data/final_data/process_test.txt'
        self.process_dev_datapath = './data/final_data/process_dev.txt'
        self.final_data=r"E:\DailyFiles\AgentDevelopment\python\PyCharm202602\PyCharmProjects\StudyProject\TMFCode\data\final_data"

        #保存模型路径
        self.rf_model_save_path=r"./model/"
        self.model_predict_result=r"./result/"

