package com.yq.reflection;

import com.yq.Person;
import sun.reflect.Reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;


public class ReflectionDemo {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException, NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        //获取class类对象的三中方式、
        Class<?> class1 = Class.forName("com.yq.Person");
        Class<ReflectionDemo> class2 = ReflectionDemo.class;
        ReflectionDemo reflection = new ReflectionDemo();
        Class<? extends ReflectionDemo> class3 = reflection.getClass();
        System.out.println(class3);
        System.out.println(class3==class2);
        //class对象的功能
        Field password = class1.getField("password");
        System.out.println("根据属性名name获取public中指定的属性:"+password);
        Field[] fields = class1.getFields();
        System.out.println("返回类中public修饰所有的属性:");
        for (Field field : fields) {
            System.out.println(field);
        }
        System.out.println("---------------------------------------------------");
        System.out.println("返回类中所有的属性:");
        Field[] declaredFields = class1.getDeclaredFields();
        for (Field declaredField : declaredFields) {
            System.out.println(declaredField);
        }
        System.out.println("------------------------------------------------------------");
        Person person = new Person();
        password.set(person,"123");
        System.out.println(person);
        //无参构造创建对象
        Constructor<?> constructor = class1.getConstructor();
        Object o = constructor.newInstance();
        //简化构造创建对象
          Object o1 = class1.newInstance();
          //获取成员方法执行方法
        Method setAdd = class1.getMethod("setAdd", String.class);
        Person person1 = new Person();
        setAdd.invoke(person1,"xian");
        System.out.println(person1);
    }
}
