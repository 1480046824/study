package com.yq.thread;

/**
 * Thread常用API
 */
public class ThreadDemo_API {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread();
        //设置线程名称
        thread.setName("first");
        //获取线程的名称
        System.out.println(thread.getName());
        //使用构造方法设置线程并获取名称
        Thread thread2 = new Thread("two");
        System.out.println(thread2.getName());
        //获取当前正在执行的线程并获取名称
        System.out.println(Thread.currentThread().getName());
        //让线程休眠
        Thread thread3 = new Thread();
        thread3.sleep(3000);
        System.out.println(thread3.getName());
    }
}
