package com.yq.innerclass;

/**
 * 成员内部类
 */
public class InnerClass {
    private String name;
    private static String user="123123";
    public void eat(){
        System.out.println("11111111111111111111");
    }
    public class Class{
        public void ee(){
            System.out.println(name);
            System.out.println(user);
            InnerClass.this.eat();
        }
    }

}


