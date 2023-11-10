package com.yq.concurrent.pattern;

import sun.misc.Unsafe;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Logger;

/**
 * @Classname CommonThreadMethods
 * @Description 设计模式：interrupt两阶段终止
 * @Date 2023/11/8 17:36
 * @Created by Administrator
 */

public class TwoPhaseTermination {
    public static void main(String[] args) {
        TwoPhaseTermination1 twoPhaseTermination = new TwoPhaseTermination1();
        twoPhaseTermination.start();
        twoPhaseTermination.stop();
    }

    /**
     * 设计模式：interrupt两阶段终止
     */
    private static class TwoPhaseTermination1 {
        private Thread monitorThread;
        //启动监控线程
        public void start() {
            monitorThread = new Thread(new Runnable() {
                @Override
                public void run() {
                    while (true) {
                        Thread current = Thread.currentThread();
                        if (current.isInterrupted()) {
                            System.out.println("料理后事");
                            break;
                        }
                        try {
                            Thread.sleep(1000);
                            System.out.println("执行监控记录");
                        } catch (InterruptedException e) {
                            //因为sleep出现异常会清除打断标记，需要重新设置打断标记
                            current.interrupt();
                        }
                    }
                }
            }, "monitor");
            monitorThread.start();
        }

        //停止监控线程
        public void stop(){
            monitorThread.interrupt();
        }
    }

}




