package com.yq.factory.abstractfactory;

/**
 * 抽象工厂模式：抽象产品
 */
public abstract class Dessert {
    //获取名称
    public abstract void getName();
    //打包
    public void pack(){
        System.out.println("打包");
    }
}
