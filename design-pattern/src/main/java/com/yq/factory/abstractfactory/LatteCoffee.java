package com.yq.factory.abstractfactory;

/**
 * 抽象工厂模式：具体工厂
 */
public class LatteCoffee extends Coffee {
    @Override
    public void getName() {
        System.out.println("拿铁咖啡");
    }
}
