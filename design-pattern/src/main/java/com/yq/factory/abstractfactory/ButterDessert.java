package com.yq.factory.abstractfactory;

/**
 * 抽象工厂模式：具体产品
 */
public class ButterDessert extends Dessert {
    @Override
    public void getName() {
        System.out.println("奶油");
    }
}
