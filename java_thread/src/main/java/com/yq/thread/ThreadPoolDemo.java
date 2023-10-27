package com.yq.thread;

import java.util.concurrent.*;

/**
 * 使用ExecutorService的实现类ThreadPoolExecutor创建线程池对象
 * 线程池处理Runnable线程任务
 * 线程池处理Callable线程任务
 */
public class ThreadPoolDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //创建线程池对象
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 5, 4, TimeUnit.SECONDS,
                new ArrayBlockingQueue<Runnable>(5), Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());
        //创建线程任务对象
        MyRunnable2 myRunnable = new MyRunnable2();
        //线程池处理Runnable线程任务
        threadPoolExecutor.execute(myRunnable);
        threadPoolExecutor.execute(myRunnable);
        threadPoolExecutor.execute(myRunnable);

        threadPoolExecutor.execute(myRunnable);
        threadPoolExecutor.execute(myRunnable);
        threadPoolExecutor.execute(myRunnable);
        threadPoolExecutor.execute(myRunnable);
        threadPoolExecutor.execute(myRunnable);

        threadPoolExecutor.execute(myRunnable);
        threadPoolExecutor.execute(myRunnable);

        threadPoolExecutor.execute(myRunnable);

        //创建线程任务对象
        MyCallable2 myCallable2 = new MyCallable2();
        //线程池处理Callable线程任务
        Future<String> submit = threadPoolExecutor.submit(myCallable2);
        //打印线程任务的返回值
        System.out.println(submit.get());

    }
}

//创建Runnable线程任务
class MyRunnable2 implements  Runnable{

    public void run() {
        for (int i=0;i<5;i++){
        System.out.println(Thread.currentThread().getName()+"执行了~~~"+i);
    }
    }
}
//创建Callable线程任务
class MyCallable2 implements Callable<String>{
    public String call() throws Exception {
        return Thread.currentThread().getName()+"callable....";
    }
}
