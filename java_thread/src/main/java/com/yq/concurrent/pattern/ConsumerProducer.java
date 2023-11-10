package com.yq.concurrent.pattern;


import java.security.GuardedObject;
import java.util.LinkedList;
import java.util.List;

/**
 * @Classname ConsumerProducer
 * @Description 异步模式之生产者消费者
 * @Date 2023/11/10 11:44
 * @Created by Administrator
 */
public class ConsumerProducer {

    class MessageQueue {
        //消息的队列集合
        private LinkedList<Message> queue = new LinkedList<>();
        //队列容量
        private int capacity;

        public MessageQueue(int capacity) {
            this.capacity = capacity;
        }

        //消费消息
        public Object consumerMessage() {
            //检查队列是否为空
            synchronized (queue) {
                while (queue.isEmpty()) {
                    try {
                        queue.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            //从队列获取消息并返回；唤醒producerMessage(Object message)方法
            Message message = queue.poll();
            queue.notifyAll();
            return message.getValue();
        }

        //生产消息
        public void producerMessage(Message message) {
            //检查队列是否已满
            synchronized (queue){
                while(queue.size() == capacity){
                    try {
                        queue.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            //向队列中存放消息，并唤醒consumerMessage()方法
            queue.offer(message);
            queue.notifyAll();
        }
    }

     final class Message {
        private int id;
        private Object value;

         public Message(int id, Object value) {
             this.id = id;
             this.value = value;
         }

         public Object getValue() {
             return value;
         }
     }

}
