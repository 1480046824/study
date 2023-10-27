package com.yq.thread;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 模拟线程安全问题: 小明和小红向10000元的银行卡 同时向取出10000元
 */
public class ThreadDemo_safe {
    public static void main(String[] args) {
        //模拟共同账号
        Account account = new Account("ICBC-111", 10000);
        //小明取10000
        Thread thread1 = new MyThread2("小明",10000,account);
        thread1.start();
        //小红取10000
        Thread thread2=new MyThread2("小红",10000,account);
        thread2.start();
    }
}
/**
 * 设置 线程任务
 */
class MyThread2 extends Thread{
    private double money;
    private Account account;
    public MyThread2(String name,double money,Account account) {
        super(name);
        this.money=money;
        this.account=account;
    }

    @Override
    public void run() {
        //获取余额
        double acc = account.getBalance();
        //判断余额够不够
        if(money<=acc){
            //取钱操作
            System.out.println(Thread.currentThread().getName()+"取钱成功："+money);
            this.account.setBalance(account.getBalance()-money);
            System.out.println("余额剩余："+account.getBalance());
        }
    }
}

/**
 * 设置共同账户
 */
class Account{
    private final Lock lock= new ReentrantLock();;
    private String id;
    private double balance;

    public Account() {
    }

    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public Lock getLock() {
        return lock;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}