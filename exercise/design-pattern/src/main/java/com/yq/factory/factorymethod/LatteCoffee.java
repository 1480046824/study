package com.yq.factory.factorymethod;

/**
 * 工厂方法模式：具体工厂
 */
public class LatteCoffee extends Coffee {
    @Override
    public void getName() {
        System.out.println("拿铁咖啡");
    }
}
