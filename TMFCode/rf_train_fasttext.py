"""
用于 实现fastText模型训练 和 保存模型的动作.
"""
import datetime

import fasttext

import utils
from config import *

cfg = Config()
#获取当前时间
current_time = datetime.datetime.now().date().today().strftime("%Y%m%d")

#模型保存和训练
def train_fasttext(input_datapath,autotune_datapath,test_datapath,save_model_path,sentence= "俄 达吉斯坦 共和国 一名 区长 被 枪杀"):
    # 1、模型训练
    model = fasttext.train_supervised(
        input=input_datapath,
        autotuneValidationFile=autotune_datapath,
        # thread=1, ## 单线程，确保可复现性
        verbose=3,  # 输出调参过程
    )
    #2.模型预测
    pred_label, pred_prob = model.predict(sentence)
    print(f"预测结果: 标签={pred_label[0]}, 概率={pred_prob[0]:.4f}")
    #3.模型评估
    """
    词级别: 样本数=10000, 精确率=0.9204, 召回率=0.9204
    字符级别：样本数=10000, 精确率=0.9199, 召回率=0.9199
    """
    res = model.test(test_datapath)
    print(f"测试结果: 样本数={res[0]}, 精确率={res[1]:.4f}, 召回率={res[2]:.4f}")
    #4.模型保存
    model.save_model( save_model_path)
    print(f"模型已保存至: {save_model_path}")

if __name__ == '__main__':
    #词级别
    save_model_path = cfg.rf_model_save_path + f"/rf_model_fasttext_word_{str(current_time)}.bin"
    input_datapath  =  cfg.final_data + r"./process_train_fasttext_word.txt"
    autotune_datapath=   cfg.final_data + r"./process_dev_fasttext_word.txt"
    test_datapath = cfg.final_data + r"./process_test_fasttext_word.txt"
    utils.check_files(input_datapath,autotune_datapath,test_datapath)
    train_fasttext(input_datapath,autotune_datapath,test_datapath,save_model_path)
    #字符级别
    save_model_path = cfg.rf_model_save_path + f"/rf_model_fasttext_char_{str(current_time)}.bin"
    input_datapath =  cfg.final_data + r"./process_train_fasttext_char.txt"
    autotune_datapath = cfg.final_data + r"./process_dev_fasttext_char.txt"
    test_datapath = cfg.final_data + r"./process_test_fasttext_char.txt"
    utils.check_files(input_datapath,autotune_datapath,test_datapath)
    sentence = "俄 达 吉 斯 坦 共 和 国 一 名 区 长 被 枪 杀"
    train_fasttext(input_datapath, autotune_datapath, test_datapath, save_model_path,sentence)