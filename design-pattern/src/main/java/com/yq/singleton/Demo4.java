package com.yq.singleton;

/**
 * 单例设计模式---饱汉模式：双重检查方式
 */
public class Demo4 {
    //创建对象
    private static Demo4 instance;
    //对外暴露获取对象的方法
    public static Demo4 getInstance(){
        if(instance == null){
            synchronized(Demo4.class){
                if (instance == null) {
                    instance = new Demo4();
                }
            }
        }
        return Demo4.instance;
    }
}
