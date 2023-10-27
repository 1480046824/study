package com.yq.singleton;

import org.junit.jupiter.api.Test;

/**
 * 单例设计模式：饿汉模式---静态代码块方式 测试
 */
public class Demo2Test {
    @Test
    public void createInstance(){
        Demo2 instance = Demo2.getInstance();
        Demo2 instance1 = Demo2.getInstance();
        System.out.println(instance == instance1);
    }
}
