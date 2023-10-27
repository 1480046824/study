package com.yq.proxy;

import com.yq.dao.UserMapper;
import com.yq.pojo.Static;

/**
 * 静态代理：代理对象
 */
public class StaticProxy implements UserMapper {
    private Static static1;
    public StaticProxy(Static static1) {
       this.static1=static1;
    }

    @Override
    public void sing() {
        long start = System.currentTimeMillis();
        static1.sing();
        long destroy = System.currentTimeMillis();
        System.out.println("sing执行一次用时： "+(destroy-start)+"ms");
    }

    @Override
    public void jump() {
        long start = System.currentTimeMillis();
        static1.jump();
        long destroy = System.currentTimeMillis();
        System.out.println("jump执行一次用时： "+(destroy-start)+"ms");

    }

    @Override
    public void rap() {
        long start = System.currentTimeMillis();
        static1.rap();
        long destroy = System.currentTimeMillis();
        System.out.println("rap执行一次用时： "+(destroy-start)+"ms");
    }
}
