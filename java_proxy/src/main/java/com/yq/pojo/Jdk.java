package com.yq.pojo;

import com.yq.dao.UserMapper;

/**
 * jdk动态代理对象：被代理对象
 */
public class Jdk implements UserMapper {
    @Override
    public void sing() {
        System.out.println("sing...");
    }

    @Override
    public void jump() {
        System.out.println("jump...");
    }

    @Override
    public void rap() {
        System.out.println("rap...");
    }
}
