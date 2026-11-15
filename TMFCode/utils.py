"""
utils脚本主要实现了train.txt相关数据读取加载切分，以及DataSet、DataLoader的构建，最终输出符合模型需求的数据格式。
Example:
    input_ids=> [[101, 704, 1290, 1957, 2094, 2110, 7368, 8038, 3315, 4906, 2231, 3613, 788, 122, 683, 689, 2875, 4511, 4495, 102, 0, 0, 0, 0], [101, 697, 1921, 817, 5381, 4991, 5520, 1400, 7028, 7028, 6837, 7443, 8038, 976, 702, 5381, 4991, 4955, 4994, 6206, 1914, 2208, 7178, 102]]
    labels=> [3, 4]
    attention_mask=> [[1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0], [1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1]]

"""
import os

import jieba
import torch
from openai.types.beta.realtime import transcription_session_updated_event
from sklearn.metrics import accuracy_score, precision_score, recall_score, f1_score, classification_report
from torch import Tensor
from torch.utils.data import Dataset, DataLoader
from tqdm import tqdm

from bert_classifier_model import BertClassifier
from config import *

cfg = Config()


def load_raw_data(file_path):
    """
    读取原始数据文件，解析为文本和标签。
    参数：
        file_path (str): 数据文件路径（如dev2.txt）。
    返回：
        List[Tuple[str, int]]: 包含(文本, 标签)的列表。
    """
    with open(file_path, "r", encoding="utf-8") as f:
        data = []
        for line in tqdm(f, desc="Loading data"):
            line = line.strip()
            if not line:
                continue
            text, lable = line.split("\t")
            data.append((text, int(lable)))
        print(f"读取原始数据文件，解析为文本和标签:{data[:5]}")
    return data


# 自定义数据集
class TextDataset(Dataset):
    def __init__(self, data):
        self.data = data

    def __getitem__(self, index):
        x = self.data[index][0]
        y = self.data[index][1]
        return x, y

    def __len__(self):
        return len(self.data)


# 构建dataloader
def build_dataloader():
    """
    构建训练集、验证集和测试集的数据加载器 (DataLoader)。

    该函数会依次读取原始文本数据，将其封装为自定义的 TextDataset 对象，
    并最终实例化为 PyTorch 的 DataLoader。其中训练集开启了随机打乱（shuffle），
    验证集和测试集保持原有顺序。所有加载器均使用自定义的 collate_fn 进行批处理。

    Returns:
        tuple: 包含三个 DataLoader 对象的元组，顺序依次为：
            - train_dataloader (DataLoader): 训练集加载器（shuffle=True）。
            - test_dataloader (DataLoader): 测试集加载器（shuffle=False）。
            - dev_dataloader (DataLoader): 验证集加载器（shuffle=False）。

    Raises:
        FileNotFoundError: 如果配置文件中指定的数据文件路径不存在，底层加载函数会抛出异常。

    Note:
        - 默认使用配置文件 `cfg` 中的 `batch_size` 作为批次大小。
        - 验证集和测试集必须设置 `shuffle=False`，以保证评估结果的稳定性和可复现性。
    """
    # 加载原始数据
    train_data = load_raw_data(cfg.train_datapath)
    test_data = load_raw_data(cfg.test_datapath)
    dev_data = load_raw_data(cfg.dev_datapath)
    # 创建Dataset
    train_dataset = TextDataset(train_data)
    test_dataset = TextDataset(test_data)
    dev_dataset = TextDataset(dev_data)
    # 创建DataLLoader
    train_dataloader = DataLoader(train_dataset, cfg.batch_size, shuffle=True, collate_fn=collate_fn)
    test_dataloader = DataLoader(test_dataset, cfg.batch_size, shuffle=False, collate_fn=collate_fn)
    dev_dataloader = DataLoader(dev_dataset, cfg.batch_size, shuffle=False, collate_fn=collate_fn)
    return train_dataloader, test_dataloader, dev_dataloader


def collate_fn(batch):
    """
    DataLoader的collate_fn，处理分词、统一padding、mask生成和Tensor转换。

    Args:
        batch (List[Tuple[str, int]]): 批次数据，包含(文本, 标签)。
        tokenizer (BertTokenizer): BERT分词器。
        padding_size (int): 统一padding长度（默认28，基于文本长度统计）。
        device (str): 设备（"cpu"或"cuda"）。

    Returns:
        Tuple[torch.Tensor, ...]: (input_ids, seq_len, attention_mask, labels) 的Tensor格式。
    """
    # 提取文本和标签
    texts = [item[0] for item in batch]
    labels = [item[1] for item in batch]
    # 批量分词，自动添加 [CLS] 和 [SEP]  add_special_tokens  # padding，统一处理
    text_tokens = cfg.tokenizer.batch_encode_plus(texts, padding=True)
    token_ids_list = text_tokens["input_ids"]
    token_attention_mask_list = text_tokens["attention_mask"]
    # 转为 Tensor
    input_ids = torch.tensor(token_ids_list)
    attention_mask = torch.tensor(token_attention_mask_list)
    labels = torch.tensor(labels)
    return input_ids, attention_mask, labels


# 评估模型性能.
def model2dev(model, data_loader, device):
    """
    在验证和测试集上 评估BERT分类模型的性能.

    Args:
        model: 分类模型.
        data_loader: 数据加载器
        device: 设备 cuda 或者 cpu

    Returns:
        元组形式(分类报告, F1分数, 准确率, 精确率, 召回率)
    """
    # 设置模型为评估模式
    model.eval()
    # 初始化列表:存储预测结果 和 真实结果标签
    all_predicts, all_labels = [], []
    # 禁止梯度计算
    with torch.no_grad():
        # 遍历数据加载器, 逐批次进行预测.
        for i, batch in enumerate(tqdm(data_loader, f"Bert Classifier Evaluate ...." ,ncols=120)):
            # 取批次数据并移动到设备
            input_ids, attention_mask, labels = batch
            input_ids = input_ids.to(device)
            attention_mask = attention_mask.to(device)
            labels = labels.to(device)
            # 前向传播
            logits = model(input_ids, attention_mask)
            # 获取预测结果（logits 的形状是 [batch_size, num_classes]）
            predicts = torch.argmax(logits, dim=1)
            #存储预测和真实标签(sklearn 的评估函数只认识 CPU 上的数据所以需要转回 CPU)
            all_predicts.extend(predicts.cpu().tolist())
            all_labels.extend(labels.cpu().tolist())
        # 计算分类报告, F1分, 准确率, 精确率, 召回率.
        report = classification_report(all_labels, all_predicts)
        acc = accuracy_score(all_labels, all_predicts)
        precision = precision_score(all_labels, all_predicts, average='macro')
        recall = recall_score(all_labels, all_predicts, average='macro')
        f1 = f1_score(all_labels, all_predicts, average='macro')
        return report, f1, acc, precision, recall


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


if __name__ == '__main__':
    # 构建 DataLoader
    train_dataloader, test_dataloader, dev_dataloader = build_dataloader()
    # #遍历 DataLoader
    # for batch in train_dataloader:
    #     input_ids, attention_mask, labels = batch
    #     print("input_ids=>", input_ids.tolist())
    #     print("labels=>", labels.tolist())
    #     print("attention_mask=>", attention_mask.tolist())
    #     # breakpoint()
    #评估模型性能
    model = BertClassifier()
    model.load_state_dict(torch.load(cfg.rf_bert_model_save_path, weights_only=True))
    report, f1, acc, precision, recall = model2dev(model, test_dataloader,cfg.device)
    print(f'验证集F1: {f1:.4f}, 准确率: {acc:.4f}, 精确率: {precision:.4f}, 召回率: {recall:.4f}\n')
