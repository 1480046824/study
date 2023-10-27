package com.yq.singleton;

import org.junit.jupiter.api.Test;

/**
 * 单例设计模式---饱汉模式： 静态内部类 测试
 */
public class Demo6Test {
    @Test
    public void createInstance(){
        Demo6 instance = Demo6.getInstance();
        Demo6 instance1 = Demo6.getInstance();
        System.out.println(instance == instance1);
    }
}
