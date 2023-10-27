package com.yq.queue;

import org.junit.Assert;
import org.junit.Test;

/**
 * @author :
 * @description : 队列测试
 * @createTime : 2023/10/14 20:47
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class ArrayQueue2Test {
    @Test
    public void mainTest(){
        //测试队列加入元素
        ArrayQueue2<Integer> queue = new ArrayQueue2<>(8);
        Assert.assertTrue(queue.offer(1));
        Assert.assertTrue(queue.offer(2));
        Assert.assertTrue(queue.offer(3));
        Assert.assertTrue(queue.offer(4));
        Assert.assertTrue(queue.offer(5));
        for (Integer integer : queue) {
            System.out.println(integer);
        }
        Assert.assertEquals(Integer.valueOf(1), queue.poll());
        Assert.assertEquals(Integer.valueOf(2), queue.poll());
        Assert.assertEquals(Integer.valueOf(3), queue.poll());
        Assert.assertEquals(Integer.valueOf(4), queue.poll());
        Assert.assertEquals(Integer.valueOf(5), queue.peek());
        Assert.assertEquals(Integer.valueOf(5), queue.poll());
        Assert.assertTrue(queue.isEmpty());
    }
}
