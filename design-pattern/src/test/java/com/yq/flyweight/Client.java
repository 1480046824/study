package com.yq.flyweight;

import org.junit.jupiter.api.Test;

/**
 * 享元模式 测试
 */
public class Client {
    @Test
    public void test(){
        AbstractBox lBox = BoxFactory.getBoxFactory().createBox("lBox");
        lBox.display("白");
        AbstractBox lBox1 = BoxFactory.getBoxFactory().createBox("lBox");
        System.out.println(lBox == lBox1);
    }
}
