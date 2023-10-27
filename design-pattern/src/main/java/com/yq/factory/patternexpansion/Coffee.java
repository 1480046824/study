package com.yq.factory.patternexpansion;

/**
 * 简单工厂模式：抽象产品
 */
public abstract class Coffee {
    //咖啡名称
    public abstract void getName();
    //加糖
    public void addSugar(){
        System.out.println("加糖");
    }
    //加奶
    public void addMilk(){
        System.out.println("加奶");
    }
}
