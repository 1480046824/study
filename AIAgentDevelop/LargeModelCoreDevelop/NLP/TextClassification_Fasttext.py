"""
案例:
    演示FastText实现 文本分类案例.

文本分类的几种场景:
    二分类问题:
    单标签多分类:
    多标签多分类:
        一般会拆解成 多个 二分类问题解决.

例如: 数据格式如下, 如何处理呢?
        标签1           标签2           标签3                    特征数据
    __label__flavor __label__spices __label__chemistry Flavor and Chemical Composition of Thyme

思路:
    转成 多个 二分类问题即可, 例如:
        Flavor and Chemical Composition of Thyme   __label__flavor
        Flavor and Chemical Composition of Thyme   __label__spices
        Flavor and Chemical Composition of Thyme   __label__chemistry

细节:
    1. FastText确实训练和预测较快, 但是精度相对不是特别高, 我们可以优化下.
    2. 优化思路为(参考):
        1. 对数据做预处理, 统一小写, 单词和符号分离...
        2. 修改训练的轮数.
        3. 调整学习率.
        4. 增加N-Gram
        5. 调整损失函数
        6. 自动调参.
        7. 生产环境中, 可能会涉及 多标签多分类的问题, 一般会拆解成 多个二分类来解决.
        8. 保存和加载模型.

开启auto模式的模型训练：
# autotuneValidationFile参数需要指定验证数据集所在的路径它将在验证集是使用随机搜索的方法寻找最优的超参数
# 使用autotuneDuration参数可以控制随机搜索的时间，单次搜索 默认是300，单位秒.根据不同的需求, 可以延长或者缩短时间.
# 自动调节的超参数包含这些内容:
   lr                         学习率 default 0.1
   dim                        词向量维度 default 100
   ws                         上下文窗口大小 default 5， cbow
   epoch                      epochs 数量 default 5
   minCount                   最低词频 default 5
   wordNgrams                 n-gram设置 default 1
   loss                       损失函数 {hs,softmax} default softmax
   minn                       最小字符长度 default 0
   maxn                       最大字符长度 default 0
   dsub                       dsub ，全称为 "dimension subsampling"，用于控制输入向量的子采样率，以减少模							                           型的计算复杂度和内存占用。它通过降低词嵌入（输入向量）的维度来加速训练和压缩模型。
# 如何观察超参数调整过程，verbose: 该参数决定日志打印级别, 当设置为3, 可以将当前正在尝试的超参数打印出来。
"""
import fasttext

def multi_label():
    #训练模型
    model = fasttext.train_supervised(
        input='./data/cooking_train.txt',  # 训练集
        epoch=25,  # 训练轮数
        lr=0.2,  # 学习率
        wordNgrams=2,  # n-gram
        loss='ova',  # 损失函数：hs(层次softmax适用于二分类)  ova（One-vs-All适用于多分类，ova会为每个标签独立训练一个二分类器)
        # autotuneValidationFile = './data/cooking.pre.valid', # 从手动调参改为自动调参
        # autotuneDuration = 300  # 自动调参的时间限制, 默认: 5分钟
    )
    #模型预测
    seq = "Does water that's been left to sit and then reboiled taste different from fresh water boiled once?"
    # 参1: 预测的第1条样本,   参2: k表示预测的标签数量,    参3:阈值(只有大于该阈值的标签才会被保留)
    predict = model.predict(seq,k=3,threshold=0.05)
    print(f"语句：{seq} 模型预测:{predict}")

    #模型测试
    result3 = model.test('./data/cooking_valid.txt')
    print(f'模型在测试集上的测试结果: {result3}')  # (验证集样本数量, 精度(准确率), 召回率)

    #保存模型.
    model.save_model('./model/fasttext_model.bin')

    #模型加载.
    model = fasttext.load_model('./model/fasttext_model.bin')

if __name__ == '__main__':
    multi_label()
