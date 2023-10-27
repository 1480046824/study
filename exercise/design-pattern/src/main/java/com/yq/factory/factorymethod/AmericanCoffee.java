package com.yq.factory.factorymethod;

/**
 * 工厂方法模式：具体产品
 */
public class AmericanCoffee extends Coffee {
    @Override
    public void getName() {
        System.out.println("美式咖啡");
    }
}
