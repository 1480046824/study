package com.yq.thread;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * 使用Executors(线程池的工具类)调用方法返回不同特点的线程池对象
 */
public class ThreadPoolDemo2 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
     //创建线程池对象
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        //线程池执行Callable线程任务
        Future<String> submit = executorService.submit(new MyCallable2());
        //打印线程任务的返回值
        System.out.println(submit.get());
    }
}
