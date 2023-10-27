package com.yq.factory.simplefactory;

import java.util.Objects;

/**
 * 简单工厂模式：具体工厂
 */
public class SimpleCoffeeFactory {
    private static Coffee coffee;
    public static Coffee createCoffee(String type){
        if(Objects.equals(type,"american")){
           coffee = new AmericanCoffee();
        }
        else if(Objects.equals(type,"latte")){
            coffee = new LatteCoffee();
        }
        return coffee;
    }
}
