package com.yq.singleton;

import org.junit.jupiter.api.Test;

/**
 * 单例设计模式：饿汉模式---静态代码块方式 测试
 */
public class Demo3Test {
    @Test
    public void createInstance(){
        Demo3 instance = Demo3.getInstance();
        Demo3 instance1 = Demo3.getInstance();
        System.out.println(instance == instance1);
    }
}
