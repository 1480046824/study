package com.yq.thread;

/**
 * 多线程的创建：实现Runnable接口
 */
public class ThreadDemo2 {
    public static void main(String[] args) {
        //创建线程任务对象
        Runnable myRunnable = new MyRunnable();
        //创建线程对象
        Thread myThread = new Thread(myRunnable);
        //启动线程
        myThread.start();

        /**
         * 多线程的创建：实现Runnable接口(匿名内部类方式实现)
         */
        new Thread(new Runnable() {
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("线程执行2：" + i);
                }
            }
        }).start();


        for(int i=0;i<10;i++){
            System.out.println("主线程执行："+i);
        }
    }
}
//创建线程任务类
class MyRunnable implements Runnable{

    public void run() {
        for(int i=0;i<10;i++){
            System.out.println("线程执行："+i);
        }
    }
}
