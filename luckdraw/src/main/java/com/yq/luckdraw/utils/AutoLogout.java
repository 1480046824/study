package com.yq.luckdraw.utils;


import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.utils.exception.SystemException;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class AutoLogout {
    // 存储用户最后一次操作时间的映射
    private static Map<Object, Date> lastOperationTimeMap = new HashMap<>();
    private static ScheduledExecutorService ses = Executors.newScheduledThreadPool(5);


    // 用户执行了操作，更新最后操作时间
    public static void userPerformedOperation(Object account) {
        if(account == null || "".equals(account)){
            return;
        }
        Date now = new Date();
        lastOperationTimeMap.put(account, now);
        System.out.println("用户" + account + "执行了操作，操作时间：" + now);
    }

    // 检查用户是否超时
    public static boolean checkUserTimeout(String userAccount) {
        Date lastOperationTime = lastOperationTimeMap.get(userAccount);
        if (lastOperationTime != null && isTimeout(lastOperationTime, 10 * 60 * 1000 )) {
            // 用户超时
            System.out.println("用户" + userAccount + "超时，进行自动退出");
            // 清除用户操作时间记录
            lastOperationTimeMap.remove(userAccount);
            // 进行自动退出的相关操作，如清除用户登录状态等
            UserSession.removeAttribute(userAccount);
            return true;
        }
        return false;
    }

    // 判断时间是否超时
    public static boolean isTimeout(Date startTime, long timeoutMillis) {
        return System.currentTimeMillis() - startTime.getTime() >= timeoutMillis;
    }


    public static void autoLogout(User user) {
        ThreadLocal<String> tl = new ThreadLocal<>();
        ReentrantLock lock = new ReentrantLock();
        Condition condition = lock.newCondition();
        // 开启定时器任务，每秒检测一次用户是否超时
        ScheduledFuture<?> scheduledFuture = ses.scheduleAtFixedRate(new Runnable() {
            @Override
            public void run() {
                if (UserSession.getAttribute(user.getUserAccount()) == null || checkUserTimeout(user.getUserAccount())) {
                    tl.set("true");
                    lock.lock();
                    try {
                        condition.signalAll();
                    } finally {
                        lock.unlock();
                    }
                }
            }
        }, 0, 1, TimeUnit.SECONDS);
        //当用户超时退出或主动退出终止定时任务
        new Thread(() -> {
            while (true) {
                if (!"true".equals(tl.get())) {
                    lock.lock();
                    try {
                        condition.await();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        throw new SystemException("用户自动退出异常");
                    } finally {
                        lock.unlock();
                    }

                }
                //终止当前定时任务
                scheduledFuture.cancel(true);
                tl.remove();
            }
        }).start();

//    	// 开启定时器任务，每秒检测一次用户是否超时
//        Timer timer = new Timer();
//        timer.schedule(new TimerTask() {
//            @Override
//            public void run() {
//            	while(true) {
//            		if(UserSession.getAttribute(user.getUserAccount()) == null || checkUserTimeout(user.getUserAccount())) {
//            			break;
//            		}
//            	}
//            }
//        }, 0, 1000);
//
//        // 模拟用户操作
//        userPerformedOperation(user.getUserAccount());
//        // 关闭定时
//        timer.cancel();
    }
}
