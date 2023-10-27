package com.yq.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/**
 * 多线程的创建：实现Callable、FutureTask接口
 */
public class ThreadDemo3 {
    public static void main(String[] args) {
        try {
            //创建线程任务对象
            MyCallable myCallable = new MyCallable();
            //创建FutureTask包装器对象：封装线程任务对象
            FutureTask<String> futureTask = new FutureTask<String>(myCallable);
            //创建线程对象
            Thread thread = new Thread(futureTask);
            //启动线程
            thread.start();
            System.out.println(/*获取线程任务返回值*/futureTask.get());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
//创建线程任务类
class MyCallable implements Callable<String>{

    public String call() throws Exception{
        return "线程结果1";
    }
}
