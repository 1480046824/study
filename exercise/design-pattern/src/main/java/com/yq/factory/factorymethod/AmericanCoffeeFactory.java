package com.yq.factory.factorymethod;

/**
 * 工厂方法模式：具体工厂
 */
public class AmericanCoffeeFactory implements CoffeeFactory {
    @Override
    public  Coffee createCoffee() {
        return new AmericanCoffee();
    }
}
