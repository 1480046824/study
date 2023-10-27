package com.yq.thread;

import java.util.Timer;
import java.util.TimerTask;

/**
 * 定时器：timer
 */
public class ThreadTimerDemo {
    public static void main(String[] args) {
       //创建定时器对象
          Timer timer = new Timer();
        //设置定时任务
        TimerTask task=new TimerTask() {
            @Override
            public void run() {
                System.out.println("我执行了");
            }
        };
        //定时器处理定时任务
        timer.schedule(task,3000,2000);
    }

}
