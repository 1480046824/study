package com.yq;

import com.yq.dao.UserMapper;
import com.yq.pojo.Jdk;
import com.yq.proxy.JdkProxy;
import com.yq.proxy.StaticProxy;

/**
 * jdk动态代理
 */
public class JdkProxyDemo {
    public static void main(String[] args) {
        UserMapper jdk = new Jdk();
        UserMapper jdkProxy =(UserMapper) new JdkProxy(jdk).getProxyInstance();
        jdkProxy.jump();
    }
}
