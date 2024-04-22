# 1.EPS网络协议栈
## 1.1E-UTRAN 空中接口协议栈
- 定义：是3GPP标准委员会在第4代移动通信中出现的概念。可以认为EPS=UE（User Equipment，用户设备）+LTE（4G接入网部分）+EPC（Evolved Packet Core，演进的分组核心网）。<br>
- 特点：<br>
  - 控制面、用户面协议分离
  - Uu口、X2口、S1口总体协议划分
  - NAS和AS结构划分
- 架构图：<br>
  ![alt text](./LTE_image/LTE1.1协议栈架构图.png)
- 协议解析：
  - L1（物理层）
    - PHY（Physical Layer，物理层）
  - L2（数据链路层），又称无线网络层，实现了 LTE 的无线通信功能。
    - PDCP（Packet Data Convergence Control，分组数据汇聚控制层
    - RLC（Radio Link Control，无线链路控制层）
    - MAC（Medium Access Control，媒体访问控制层）
  - L3（网络层），又称传输网络层，采用 IP 传输技术对用户面和控制面数据进行传输。
    - RRC（Radio Resource Control，无线资源控制层）
    - NAS（Non Access Stratum，非接入层协议）
````
PHY：负责处理编译码、调制解调、多天线映射以及其它电信物理层功能。是最为复杂的一层，也是最考验产品的一层协议。实际设计中，涉及诸多算法也最能体现实际芯片的性能。和硬件紧密相关，需要协同工作。

MAC：负责处理 HARQ（Hybrid Automatic Repeat reQuest，混合自动重传请求）重传与上下行调度。应该说，L2 数据链路层的精华就在于此，重传和调度能做好，对于整个产品来说，速率就能体现出来。

RLC：负责分段与连接、重传处理，以及对高层数据的顺序控制。

PDCP：负责执行报头（Header）压缩，以减少无线接口必须传送的比特流量。报头压缩机制基于 ROHC（Robust Header Compression，健壮性包头压缩）、PDHP 层在控制平面对 RRC 和 NAS 层消息进行完整性校验，在用户面不进行完整性校验。以及对数据和信令的加密。

RRC：终止于 eNB。主要负责广播 NAS 层和 AS 层的系统消息、寻呼功能、RRC 连接管理、端到端 Radio Bearer 连接的控制、移动性管理、UE 测量上报与控制、小区切换、UE 小区选择和重选等功能。

NAS：终止于 MME。主要实现 EPS Bearer 的管理、鉴权、空闲状态下的移动性处理、寻呼消息以及安全控制等功能。NAS 对于 eNB 是透明的，所有 NAS 消息，对于 eNB 而言都是透传。
````
>用户平面：主要包括 PHY 层、MAC 层、RLC 层、PDCP 层；<br>
控制平面：除了以上几层外，还包括 RRC 层，NAS 层；<br>

## 1.2EPC核心网协议栈
----------------------------------------------------------
参考：https://www.cnblogs.com/jmilkfan-fanguiju/p/12789801.html#PHY__51