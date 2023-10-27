package com.yq.singleton;

import org.junit.jupiter.api.Test;

/**
 * 单例设计模式---饱汉模式：双重检查方式 测试
 */
public class Demo4Test {
    @Test
    public void createInstance(){
        Demo4 instance = Demo4.getInstance();
        Demo4 instance1 = Demo4.getInstance();
        System.out.println(instance == instance1);
    }
}
