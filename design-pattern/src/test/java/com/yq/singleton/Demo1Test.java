package com.yq.singleton;

import org.junit.jupiter.api.Test;

/**
 * 单例设计模式：饿汉模式---静态变量方式 测试
 */
public class Demo1Test {
    @Test
    public void createInstance(){
        Demo1 instance = Demo1.getInstance();
        Demo1 instance1 = Demo1.getInstance();
        System.out.println(instance == instance1);
    }
}
