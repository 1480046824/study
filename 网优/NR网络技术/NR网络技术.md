# 1 协议架构
## 1.1 5G网络架构
5G网络将采用服务化架构(SBA)，相对于传统网络，采用NFV技术对网络功能进行虚拟化，不同的VNP将提供不同的服务以提高网络处理能力和网络灵活性
![alt text](./NR_image/NR-网络架构图.png)
````
网元功能:
AMF:接入和移动管理功能
    · 注册管理:连接管理、移动性管理、接入身份验证、授权等
    · 转发SM消息、合法监听
SMF:会话管理功能
    · 会话管理:IP地址分配㴪吩和管理、选择和控制UPE
    · 合法监听、计费数据收集等
UPF:用户平面功能
    · 用户面锚点、分组路由和转发、策略规则实施下行数据缓存、触发下行数据到达通知、合法监听、流量报告等
UDM:统一数据管理
    · 签约数据管理、UE的服务NF注册管理、产生3GPP AKA身份验证凭据、接入授权、用户管通
PCF:策略控制功能
    · 提供策略规则:相关策窶碸略锽橼规则给AMF、SMF
NRF:网络功能存储
    · NF服务发现
    · 维护NF信息:可用性及其支持服务
AUSF：鉴权服务功能
    · 支持统一的鉴权服务:3GPP接入和非3GPP接入鉴权
NSSF: 网络切片选择功能
    · 选择网络切片、确定允縠菏许的NSSAI和配置的NSSAI
NEF: 网络开放功能
    · 对第三方放开NF能力和事件
    · 向3GPP提供第三方网元信息
    · 内部外部信息翻译
````
## 1.2 5G网络接口与协议

### 1.2.1控制面协议栈
![alt text](./NR_image/NR-控制面协议栈.png)
### 1.2.2用户面协议栈 
![alt text](./NR_image/NR-用户面协议栈.png)
### 1.2.3RAN主要接口
![alt text](./NR_image/NR-RAN主要接口.png)
- 接入网与核心网的接口
![alt text](./NR_image/NR-NG接口协议栈.png)
- 接入网与接入网的接口
![alt text](./NR_image/NR-Xn接口控制面协议栈.png)
![alt text](./NR_image/NR-Xn接口用户面协议栈.png)
- 接入网内部的接口
![alt text](./NR_image/NR-F1控制面协议栈.png)
![alt text](./NR_image/NR-F1用户面协议栈.png)
# 2空中接口
## 2.1物理层资源
- 无线帧：NR无线帧长度为10ms，分为10个子帧。每个帧分为两个半帧，长度为5ms，0 ~ 4为半帧0，5 ~ 9为半帧1.
- 时隙：NR中时隙长度不固定，随参数u改变，以时隙为单位调度，TTI可变
- ![alt text](./NR_image/NR-时隙表.png)
- 资源栅格(Resource Grid)
  - RE(Resource Element):资源栅格中的一个元素。是时域的一个OFDM符号，频域的一个子载波
  - 资源粒子可以由唯一的标识(k，l)确定
    - k:频域索引
    - l:时域索引
- 资源块(resource blocks)
  - RB在频域上由连续的12个子载波组成
  - CRB: 从0开始计数，CRB数量
  - BWP: 指定u对应的一部分连续的CRB
    - 作用：带宽自适应；不同时刻分配不同的BWP就是带宽自适应
  - PRB: 每个bandwidth part(BWP)内的资源块
- 天线端口：NR通过天线端口来扩展空间资源
  - 下行天线端口
    - PDSCH:天线端口从1000开始（单用户最多同时支持8流的数据传输 多用户最大支持16流同时传输）
    - PDCCH:天线端口从2000开始
    - CSI-RS:天线端口从3000开始
    - SS/PBCH:天线端口从4000开始
  - 上行天线端口
    - PUSCH：天线端口从0开始
    - SRS:天线端口从1000开始
    - PUCCH: 天线端口从2000开始
    - PRACH: 天线端口4000
## 2.2上行物理信道
上行信道映射：
![alt text](./NR_image/NR-上行信道.png)
````
上行参考信号：
    DM-RS:解调参考信号，伴随PUSCH/PUCCH传输
    PT-RS:相位跟踪参考信号，只伴随PUSCH信道传输
    SRS:探测参考信号，UE可以配置多个SRS资源组，不同资源组可以同时传输
PUCCH(物理上行控制信道):PUCCH携带UCI,包含以下信息：CSI(Channel-state information):PMI/RI/CQI;ACK/NACK;Scheduling Request
PUSCH支持两种传输方案:
    · 基于码本的传输和基于非码本的传输
        - 基于码本的传输，gNB通过DCI向UE提供传输预编码矩阵指示
        - 基于非码本的传输，UE通过来自DCI的宽带SRI字段来确定其PUSCH预编码器。
    · PUSCH支持基于DM-RS的闭环空分复用。
    · SU-MIMO最多支持4层传输，单个码字。
PRACH
    · PRACH信道由CP，Preamble码和空白的GT组成
    · Preamble码共有64种，由一个根序列经过循环位移产生  
        - 根序列有两种长度:839、139
    · CP、Preamble长度和GT长度都是可变的，以应用于不同的场景
````
## 2.3下行物理信道
下行物理信道映射：
![alt text](./NR_image/NR-下行物理信道.png)
````
下行参考信号：
    DM-RS：解调参考信号，伴随PDSCH/PDCCH/PBCH传输
    PT-RS: 相位跟踪参考信号，只伴随PDSCH信道传输
    CSI-RS:小区状态信息，时间/频率跟踪、CSI计算、RSRP计算及移动性处理
同步信号PSS/SSS:
    · NR的同步信号SS(synchronization signal)分为PSS和SSS
    · 长度127,均在SSB中传输
        - 解调PSS可以获得小区组内ID[取值范围0~2]
        - 接收PSS/SSS取得时间与频率同步
        - 物理层小区ID共1008个，0-1007
PBCH:
    · PBCH携带MIB信息、
    · MIB包含小区重要信息和获取SIB1所需的信息
        系统帧号:字符串(长度6)
        公共子载波间隔:枚举{scs15or60,scs30or120}
        SSB子载波偏置:整数(0.15)
        TypeA DMRS位置:枚举 {pos2, pos3}
        SIB1的PDCCH配置:整数(0..255)
        小区禁止:枚举 {barred, notBarred}
        同频重选:枚举 {allowed, notAllowed}
        备用:字符串(长度1)
PDCCH:
    · PDCCH传输下行控制信息DCI
    · PDCCH占用的资源支持不同聚合等级，不同的聚合等级指示为了PDCCH信道分配CCE数量，gNB可以根据需要如无线环境、容量等决定何种CCE聚合等级。
PDSCH:
    · PDSCH信道携带BCH(SIB)、PCH和DL-SCH，所占用资源由PDCCH指示
    · PDSCH支持最多两个码字(codewords)，当前单用户MIMO最大支持8流，多用户MIMO最大支持16流
````