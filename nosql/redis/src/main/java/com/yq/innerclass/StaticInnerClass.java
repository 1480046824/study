package com.yq.innerclass;

import org.w3c.dom.ls.LSOutput;

/**
 * 静态内部类
 */
public class StaticInnerClass {
    private String name;
    private static String user="123123";
    public void eat(){
        System.out.println("11111111111111111111");
    }
    //创建内部类
    public static class StaticClass{
        public void ee(){
            System.out.println(user);
        }
    }


}
class Test1{

    public static void main(String[] args) {
        /**
         * 测试静态内部类
         */
        StaticInnerClass.StaticClass staticClass = new StaticInnerClass.StaticClass();
        staticClass.ee();
        /**
         * 测试成员内部类
         */
        InnerClass.Class b=new InnerClass().new Class();
        b.ee();
    }


}


