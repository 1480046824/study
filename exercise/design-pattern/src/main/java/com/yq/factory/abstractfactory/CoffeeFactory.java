package com.yq.factory.abstractfactory;

/**
 * 抽象工厂模式：抽象工厂
 */
public interface CoffeeFactory {
    Coffee createCoffee();
    Dessert createDessert();
}
