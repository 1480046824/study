package com.yq.singleton;

/**
 *  单例设计模式---饱汉模式：方式一
 */
public class Demo3 {
    //定义对象
    private static Demo3 instance;
    //对外暴露获取对象的方法
    public static Demo3 getInstance(){
        if(instance==null){
            instance = new Demo3();
        }
        return Demo3.instance;
    }
}
