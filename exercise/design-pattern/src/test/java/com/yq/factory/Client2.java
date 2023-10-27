package com.yq.factory;

import com.yq.factory.abstractfactory.AmericanButterFactory;
import com.yq.factory.abstractfactory.Coffee;
import com.yq.factory.abstractfactory.CoffeeFactory;
import org.junit.jupiter.api.Test;

/**
 * 抽象工厂模式 测试
 */
public class Client2 {
    @Test
    public void buyCoffee(){
        CoffeeFactory factory = new AmericanButterFactory();
        factory.createCoffee().getName();
        factory.createDessert().getName();
    }
}
