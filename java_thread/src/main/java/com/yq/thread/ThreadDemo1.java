package com.yq.thread;

/**
 * 多线程的创建方式：继承Thread
 */
public class ThreadDemo1 {
    public static void main(String[] args) {
        //创建线程对象
        Thread myThread = new MyThread();
        //启动线程
        myThread.start();

        for(int i=0;i<5;i++){
            System.out.println("主线程执行："+i);
        }
    }
}
//创建线程任务类
class MyThread extends Thread{

    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println("线程执行："+i);
        }
    }
}
