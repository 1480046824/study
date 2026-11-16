"""
投满分文本多分类: 配置类

在我们进入数据分析或者模型构建，通常我们会先实现一个配置文件config.py，方便我们对一些文件数据路径管理。这种方式在实际的生产环境中，非常常见，而不是直接将路径硬编码到我们的代码中。所以当我们拿到项目时候，先查看配置文件，并切换为自己对应的路径。

目的：方便我们的管理以及维护。

"""
import torch
from transformers import BertTokenizer, BertModel, BertConfig


class Config(object):
    def __init__(self):
        # 项目根目录
        self.root_path = 'E:/DailyFiles/AgentDevelopment/python/PyCharm202602/PyCharmProjects/StudyProject/TMFCode'

        # 原始数据路径
        self.train_datapath = self.root_path + '/data/train.txt'
        self.test_datapath = self.root_path + '/data/test.txt'
        self.dev_datapath = self.root_path + '/data/dev.txt'
        self.stop_words_path = self.root_path + '/data/stopwords.txt'
        self.class_datapath = self.root_path + '/data/class.txt'
        self.class_list = [line.strip() for line in open(self.class_datapath, encoding="utf-8")]  # 类别名单

        # 预处理数据路径
        self.final_data = self.root_path + "/data/final_data"
        self.process_train_datapath = self.root_path + '/data/final_data/process_train.txt'
        self.process_test_datapath = self.root_path + '/data/final_data/process_test.txt'
        self.process_dev_datapath = self.root_path + '/data/final_data/process_dev.txt'

        # 模型保存路径
        self.rf_model_save_path = self.root_path + "/model/"
        self.model_predict_result = self.root_path + "/result/"
        self.basic_model_save_path = self.root_path + "/model/rf_model.pkl"
        self.tfidf_vectorizer_save_path = self.root_path + "/model/tfidf_vectorizer.pkl"
        self.fasttext_model_save_path = self.root_path + "./model/rf_model_fasttext_word_20261112.bin"
        self.rf_bert_model_save_path = self.root_path + '/model/rf_model_bert.pt'
        self.rf_bert_quantize_model_save_path = self.root_path + "/model/rf_model_bert_quantized.pt"  # 量化模型存储结果路径
        self.rf_bert_prune_model_save_path = self.root_path + "/model/rf_model_bert_prune.pt"  # 剪枝模型存储结果路径
        self.rf_bilstm_model_save_path = self.root_path + "/model/rf_model_bert_distill.pt"  # bilstm蒸馏模型存储结果路径
        # 设备配置, 自动选择训练设备, 如果GPU可用就使用GPU, 否则使用CPU
        self.device = torch.device('cuda' if torch.cuda.is_available() else 'cpu')

        # BERT模型相关配置
        self.bert_path = self.root_path + "/PretrainedModel/bert-base-chinese"  # 预训练BERT模型的路径
        self.bert_model = BertModel.from_pretrained(self.bert_path)
        self.tokenizer = BertTokenizer.from_pretrained(self.bert_path)  # BERT模型的分词器
        self.bert_config = BertConfig.from_pretrained(self.bert_path)  # BERT模型的配置



        # 训练参数配置
        self.num_classes = len(self.class_list)  # 类别数
        self.learning_rate = 5e-5  # 学习率.
        self.batch_size = 32  # 批处理大小
        self.num_epochs = 2  # 训练的轮数
        self.patience = 3    # 早停耐心值(在 patience 个 epoch 内未提升,停止训练)

        #BERT模型蒸馏 -> BILSTM模型参数配置.
        self.embed_size = 128 #嵌入维度
        self.hidden_size_lstm = 256 #LSTM隐藏状态维度
        self.num_layers = 3 #LSTM层数
        self.dropout = 0.3 #Dropout比例
        self.T = 2.0 #温度参数，用于软标签蒸馏
        self.alpha = 0.7  # 软标签和硬标签损失的权重
        self.beta = 0.1  # 中间层特征蒸馏的权重



