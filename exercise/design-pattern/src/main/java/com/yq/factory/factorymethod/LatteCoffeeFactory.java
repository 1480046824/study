package com.yq.factory.factorymethod;

/**
 * 工厂方法模式：具体工厂
 */
public class LatteCoffeeFactory implements CoffeeFactory {
    @Override
    public Coffee createCoffee() {
        return new LatteCoffee();
    }
}
