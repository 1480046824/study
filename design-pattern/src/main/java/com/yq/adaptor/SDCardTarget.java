package com.yq.adaptor;

/**
 * 目标接口
 */
public interface SDCardTarget {
    /**
     * 读取sd卡
     * @return String
     */
    String readForSD();
    /**
     * 给SD卡写入
     * @param msg
     */
    void wiredForSD(String msg);
}
