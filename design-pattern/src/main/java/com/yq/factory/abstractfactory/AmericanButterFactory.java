package com.yq.factory.abstractfactory;

/**
 * 抽象工厂模式：具体工厂
 */
public class AmericanButterFactory implements CoffeeFactory {
    @Override
    public Coffee createCoffee() {
        return new AmericanCoffee();
    }

    @Override
    public Dessert createDessert() {
        return new ButterDessert();
    }
}
