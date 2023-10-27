package com.yq.proxy;


import com.yq.pojo.Cglib;
import net.sf.cglib.proxy.Enhancer;
import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;

import java.lang.reflect.Method;

/**
 * cglib动态代理：代理对象
 */
public class cglibProxy implements MethodInterceptor {
    private Object  cglib;
    public cglibProxy(Object cglib) {
        this.cglib = cglib;
    }

    //代理对象核心执行方法
    @Override
    public Object intercept(Object o, Method method, Object[] objects, MethodProxy methodProxy) throws Throwable {
        //增强
        long start = System.currentTimeMillis();
        //被代理对象所要执行的方法
        Object invoke = method.invoke(cglib, objects);
        //增强
        long destroy = System.currentTimeMillis();
        System.out.println("执行时间为： " + (destroy - start) + "ms");
        return invoke;
    }
    //生成代理对象
    public Object getProInstance(){
        Enhancer enhancer = new Enhancer();
        //设置父类
        enhancer.setSuperclass(Cglib.class);
        enhancer.setCallback(this);
        //创建代理对象
       return  enhancer.create();
    }
}
