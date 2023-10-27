package com.yq.singleton;

/**
 * 单例设计模式：饿汉模式---静态变量方式
 */
public class Demo1 {
    //定义实例对象
    private static Demo1 instance = new Demo1();
    //对外暴露获取对象的方法
    public static Demo1 getInstance(){
        return Demo1.instance;
    }
}
