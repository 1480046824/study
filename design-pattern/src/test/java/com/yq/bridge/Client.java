package com.yq.bridge;

import org.junit.jupiter.api.Test;

/**
 * 桥接模式 测试
 */
public class Client {
    @Test
    public void test1(){
        OperatingSystem windows = new Mac(new RMVBFile());
        windows.play("小丑之花");
    }
}
