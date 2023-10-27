package com.yq.factory.abstractfactory;

/**
 * 抽象工厂模式：具体工厂
 */
public class LatteBreadFactory implements CoffeeFactory{
    @Override
    public Coffee createCoffee() {
        return new LatteCoffee();
    }

    @Override
    public Dessert createDessert() {
        return new BreadDessert();
    }
}
