package com.yq.singleton;

/**
 * 单例设计模式---饿汉模式：静态代码块
 */
public class Demo2 {
    //定义实例对象
    private static Demo2 instance;

    static{
        instance = new Demo2();
    }

    //对外暴露获取对象的方法
    public static Demo2 getInstance(){
        return Demo2.instance;
    }
}
