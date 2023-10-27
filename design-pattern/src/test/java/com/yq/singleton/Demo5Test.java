package com.yq.singleton;

import org.junit.jupiter.api.Test;

/**
 * 单例设计模式---饱汉模式： 枚举方式 测试
 */
public class Demo5Test {
    @Test
    public void createInstance(){
        Demo5 instance = Demo5.INSTANCE;
        Demo5 instance1 = Demo5.INSTANCE;
        System.out.println(instance == instance1);
    }
}
