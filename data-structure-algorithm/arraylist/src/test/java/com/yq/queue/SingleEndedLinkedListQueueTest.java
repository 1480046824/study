package com.yq.queue;

import org.junit.Test;

/**
 * @author :
 * @description : 单端链表队列测试
 * @createTime : 2023/10/14 14:56
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class SingleEndedLinkedListQueueTest {

    @Test
    public void mainTest(){
        /**
         * 测试向队列添加元素
         */
        SingleEndedLinkedListQueue<Integer> queue1 = new SingleEndedLinkedListQueue<>(3);
        queue1.offer(1);
        queue1.offer(2);
        queue1.offer(3);
        queue1.offer(4);
        queue1.loop((n) -> {
            System.out.print(n);
        });
        /**
         * 测试向队列获取元素
         */
        Integer poll = queue1.poll();
        System.out.println("移除的元素："+poll);
        for (Integer integer : queue1) {
            System.out.println(integer);
        }
        System.out.println("判断队列是否满："+queue1.isFull());
    }
}
