package com.yq.factory.patternexpansion;

import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.util.Properties;

/**
 * 具体工厂类
 */
public class CoffeeFactory {
    private static Coffee coffee;
    public static Coffee createCoffee() throws Exception {
        //获取配置文件
        Properties ps = new Properties();
        FileInputStream fis = new FileInputStream("E:\\idea\\idea_Problem\\design-pattern\\src\\main\\resources\\jdbc.properties");
        ps.load(fis);

        //创建coffee对象
        String american = ps.getProperty("american");
        String latte = ps.getProperty("latte");
        if (american != null) {
            //通过反射创建出AmericanCoffee对象
            Class aClass = Class.forName(american);
            Constructor constructor = aClass.getConstructor();
            coffee =(AmericanCoffee) constructor.newInstance();
        }
        else if(latte != null){
            //通过反射创建LatteCoffee方法
            Class aClass = Class.forName(latte);
            Constructor constructor = aClass.getConstructor();
            coffee = (LatteCoffee) constructor.newInstance();
        }
    return coffee;
    }
}
