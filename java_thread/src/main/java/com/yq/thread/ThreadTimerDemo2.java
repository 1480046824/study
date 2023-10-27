package com.yq.thread;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 定时器：创建ScheduleExecutorService对象做定时器
 */
public class ThreadTimerDemo2 {
    public static void main(String[] args) {
        //创建ScheduleExecutorService对象做定时器
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(3);
        //创建定时任务
        Runnable command=new MyRunnable2();
        //定时器处理定时任务
        scheduledExecutorService.scheduleAtFixedRate(command,3,2, TimeUnit.SECONDS);
    }
}
