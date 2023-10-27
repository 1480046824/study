package com.yq;

import com.yq.pojo.Static;
import com.yq.proxy.StaticProxy;

/**
 *静态代理
 */
public class StaticProxyDemo {
    public static void main(String[] args) {
        Static static1 = new Static();
        StaticProxy staticProxy = new StaticProxy(static1);
        staticProxy.sing();
        staticProxy.jump();
        staticProxy.rap();
    }
}
