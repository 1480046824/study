package com.yq.concurrent.pattern;



import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;

/**
 * @Classname ProtectivePause
 * @Description 同步模式之保护性暂停
 * @Date 2023/11/10 11:43
 * @Created by Administrator
 */

public class ProtectivePause {

    private final static Logger log = Logger.getLogger("com.yq.concurrent.pattern.ProtectivePause");

    public static void main(String[] args) {

//        GuardedObject guardedObject = new GuardedObject();
//        new Thread(new Runnable() {
//            @Override
//            public void run() {
//                log.info("准备消息");
//                try {
//                    Thread.sleep(5000);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
//                guardedObject.complete("complete");
//            }
//        },"t1").start();
//        new Thread(() -> {
//           log.info("获取结果："+guardedObject.get());}
//        ,"t2").start();


    }
    static  class Mailboxes{
        private static Map<Integer, GuardedObject> boxes = new Hashtable<>();
        private static int id = 1;
        // 产生唯一 id
        private static synchronized int generateId() {
            return id++;
        }

        //
        public static GuardedObject createGuardedObject() {
            GuardedObject go = new GuardedObject(generateId());
            boxes.put((Integer) go.get(), go);
            return go;
        }
        public static  GuardedObject getGuardedObject(int id){
            return boxes.get(id);
        }
        public static Set<Integer> getIds() {
            return boxes.keySet();
        }
    }
    class People extends Thread {

        @Override
        public void run() {
            //收信
            try {
                GuardedObject guardedObject = Mailboxes.createGuardedObject();
                log.info("开始收信 id: " + guardedObject.get());
                Object mail = guardedObject.get(5000);
                log.info("收到信 id: " + guardedObject.get() + "内容: " + mail);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
    }
    class Postman extends Thread{
        private  int id;
        private  String mail;
        public Postman(int id,String mail){
            this.id = id;
            this.mail = mail;
        }
        @Override
        public void run() {
            //送信
            GuardedObject guardedObject = Mailboxes.getGuardedObject(id);
            log.info("送信 id:[}"+guardedObject.get());
            guardedObject.complete(mail);
        }
    }

    private static  final class GuardedObject{
        //结果
        private Object response;

        public GuardedObject(Object response) {
            this.response = response;
        }

        //获取结果
        public Object get(){
            synchronized (this) {
                while (response == null) {
                    try {
                        this.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                return response;
            }
        }
        //在固定的时间内等待
        public Object get(long millis) throws InterruptedException {
            long base = System.currentTimeMillis();
            long now = 0;

            if (millis < 0) {
                throw new IllegalArgumentException("timeout value is negative");
            }

            if (millis == 0) {
                while (response == null) {
                    wait(0);
                }
            } else {
                while (response == null) {
                    long delay = millis - now;
                    if (delay <= 0) {
                        break;
                    }
                    wait(delay);
                    now = System.currentTimeMillis() - base;
                }
            }
            return response;
        }


        //产生结果
        public void complete(Object response){
            synchronized(this){
                this.response = response;
                this.notifyAll();
            }
        }
    }
}
