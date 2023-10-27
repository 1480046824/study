package com.yq.factory.abstractfactory;

/**
 * 抽象工厂模式：具体产品
 */
public class BreadDessert extends Dessert{
    @Override
    public void getName() {
        System.out.println("面包");
    }
}
