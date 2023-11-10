package com.yq.concurrent.methods;

import sun.misc.Unsafe;

import java.util.concurrent.locks.LockSupport;

/**
 * @Classname TestPack
 * @Description pack&unpack方法测试
 * @Date 2023/11/10 11:20
 * @Created by Administrator
 */

public class TestPark{
    public static void main(String[] args) {
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                //暂停线程
                LockSupport.park();
            }
        }, "t1");
        t1.start();
        //恢复t1线程的运行
        LockSupport.unpark(t1);
    }
}
