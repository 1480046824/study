package com.yq.factory;

import com.yq.factory.factorymethod.AmericanCoffeeFactory;
import com.yq.factory.factorymethod.Coffee;
import com.yq.factory.factorymethod.CoffeeFactory;
import org.junit.jupiter.api.Test;

/**
 * 工厂方法模式 测试
 */
public class Client1 {
    @Test
    public void buyCoffee(){
        CoffeeFactory coffeeFactory = new AmericanCoffeeFactory();
        Coffee coffee = coffeeFactory.createCoffee();
        coffee.getName();
        coffee.addMilk();
        coffee.addSugar();
    }
}
