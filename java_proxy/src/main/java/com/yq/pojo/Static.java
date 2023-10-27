package com.yq.pojo;

import com.yq.dao.UserMapper;

/**
 * 静态代理：要代理的对象
 */
public class Static implements UserMapper {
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
