package com.yq.singleton;

/**
 * 单例设计模式---饱汉模式：静态内部类方式
 */
public class Demo6 {

    private static class Instance{
       static Demo6 instance = new Demo6();
    }
    //对外暴露获取对象的方法
    public static Demo6 getInstance(){
        return Instance.instance;
    }
}
