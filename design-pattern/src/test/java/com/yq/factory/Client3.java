package com.yq.factory;

import com.yq.factory.patternexpansion.Coffee;
import com.yq.factory.patternexpansion.CoffeeFactory;
import org.junit.jupiter.api.Test;

/**
 * 工厂模式-模式扩张 测试
 */
public class Client3 {
    @Test
    public void buyCoffee() throws Exception {
        Coffee coffee = CoffeeFactory.createCoffee();
        coffee.getName();
        coffee.addMilk();
        coffee.addSugar();
    }
}
