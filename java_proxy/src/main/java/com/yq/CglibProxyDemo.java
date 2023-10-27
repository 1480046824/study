package com.yq;

import com.yq.pojo.Cglib;
import com.yq.proxy.cglibProxy;

public class CglibProxyDemo {
    public static void main(String[] args) {
        Cglib cglib = new Cglib();
        Cglib proInstance =(Cglib) new cglibProxy(cglib).getProInstance();
        proInstance.jump();
    }
}
