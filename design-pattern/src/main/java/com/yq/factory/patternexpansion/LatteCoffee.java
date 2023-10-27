package com.yq.factory.patternexpansion;



/**
 * 简单工厂模式：具体工厂
 */
public class LatteCoffee extends Coffee {
    @Override
    public void getName() {
        System.out.println("拿铁咖啡");
    }
}
