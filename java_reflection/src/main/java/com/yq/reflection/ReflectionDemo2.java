package com.yq.reflection;


import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Properties;

public class ReflectionDemo2 {
    public static void main(String[] args) throws Exception {
        Properties pros = new Properties();
        ClassLoader classLoader = ReflectionDemo2.class.getClassLoader();
        InputStream rs = classLoader.getResourceAsStream("pro.properties");
        pros.load(rs);
        String className = pros.getProperty("className");
        String methodName = pros.getProperty("MethodName");
        pros.get(methodName);
        Class<?> cls = Class.forName(className);
        Object o = cls.newInstance();
        Method mtde = cls.getMethod(methodName);
        System.out.println(mtde.invoke(o));
    }
}
