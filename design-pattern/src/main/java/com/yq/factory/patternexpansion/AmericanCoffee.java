package com.yq.factory.patternexpansion;



/**
 * 简单工厂模式：具体产品
 */
public class AmericanCoffee extends Coffee {
    @Override
    public void getName() {
        System.out.println("美式咖啡");
    }
}
