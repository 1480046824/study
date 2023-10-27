package com.yq.factory;

import com.yq.factory.simplefactory.Coffee;
import com.yq.factory.simplefactory.SimpleCoffeeFactory;
import org.junit.jupiter.api.Test;

/**
 * 简单工厂模式 测试
 */
public class Client {
    @Test
    public void buyCoffee(){
        Coffee coffee = SimpleCoffeeFactory.createCoffee("latte");
        coffee.getName();
        coffee.addMilk();
        coffee.addSugar();
    }
}
