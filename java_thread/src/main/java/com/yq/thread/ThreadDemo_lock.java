package com.yq.thread;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 线程同步：同步代码块
 */
public class ThreadDemo_lock {
    public static void main(String[] args) {
        //模拟共同账号
        Account account = new Account("ICBC-111", 10000);
        //小明取10000
        Thread thread1 = new MyThread3("小明",10000,account);
        thread1.start();
        //小红取10000
        Thread thread2=new MyThread3("小红",10000,account);
        thread2.start();
    }
}
//创建线程任务
class MyThread3 extends Thread{
    private double money;
    private Account account;

    public MyThread3(String name,double money,Account account) {
        super(name);
        this.money=money;
        this.account=account;
    }

    @Override
        //TODO 同步方法
    public synchronized void run() {
        //TODO lock对象加锁
        Lock lock = account.getLock();
        //TODO lock对象加锁--加锁
        lock.lock();
        //TODO 同步代码块
       /* synchronized("abc"){*/
        //获取余额
        double acc = account.getBalance();
            //判断余额够不够
            if (money <= acc) {
                //取钱操作
                System.out.println(Thread.currentThread().getName() + "取钱成功：" + money);
                this.account.setBalance(account.getBalance() - money);
                System.out.println("余额剩余：" + account.getBalance());
            }else{
                System.out.println(Thread.currentThread().getName() +"余额不够");
            }
            //lock对象加锁--解锁
            lock.unlock();
      /*  }*/
    }
}

