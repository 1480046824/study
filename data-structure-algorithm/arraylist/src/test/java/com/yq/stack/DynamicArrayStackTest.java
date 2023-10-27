package com.yq.stack;

import org.junit.Assert;
import org.junit.Test;

/**
 * @author :
 * @description : 基于动态数组的栈测试
 * @createTime : 2023/10/15 14:36
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class DynamicArrayStackTest {
    @Test
    public void mainTest(){
        DynamicArrayStack<Integer> stack = new DynamicArrayStack<>();
        Assert.assertTrue(stack.push(1));
        Assert.assertTrue(stack.push(2));
        Assert.assertTrue(stack.push(3));
        Assert.assertTrue(stack.push(4));
        Assert.assertTrue(stack.push(5));
        Assert.assertTrue(stack.push(6));
        Assert.assertTrue(stack.push(7));
        Assert.assertTrue(stack.push(8));
        Assert.assertTrue(stack.push(9));
        Assert.assertTrue(stack.push(10));
        Assert.assertTrue(stack.push(11));
        for (Integer integer : stack) {
            System.out.println(integer);
        }
        Assert.assertEquals(Integer.valueOf(11),stack.pop());
        Assert.assertEquals(Integer.valueOf(10),stack.pop());
        Assert.assertEquals(Integer.valueOf(9),stack.pop());
        Assert.assertEquals(Integer.valueOf(8),stack.pop());
        Assert.assertEquals(Integer.valueOf(7),stack.pop());
        Assert.assertEquals(Integer.valueOf(6),stack.pop());
        Assert.assertEquals(Integer.valueOf(5),stack.pop());
        Assert.assertEquals(Integer.valueOf(4),stack.pop());
        Assert.assertEquals(Integer.valueOf(3),stack.pop());
        Assert.assertEquals(Integer.valueOf(2),stack.pop());
        Assert.assertEquals(Integer.valueOf(1),stack.peek());
        Assert.assertEquals(Integer.valueOf(1),stack.pop());
        Assert.assertTrue(stack.isEmpty());
        for (Integer integer : stack) {
        }

    }
}
