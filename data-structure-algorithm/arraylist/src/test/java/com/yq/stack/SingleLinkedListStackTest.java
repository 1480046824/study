package com.yq.stack;

import org.junit.Assert;
import org.junit.Test;

/**
 * @author :
 * @description : 基于链表的栈测试
 * @createTime : 2023/10/15 13:40
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class SingleLinkedListStackTest {
    @Test
    public void mainTest(){
        SingleLinkedListStack<String> stack = new SingleLinkedListStack<String>(3);
        Assert.assertTrue(stack.push("1"));
        Assert.assertTrue(stack.push("2"));
        Assert.assertTrue(stack.push("3"));
        Assert.assertFalse(stack.push("4"));
        for (String s : stack) {
            System.out.println(s);
        }
        Assert.assertEquals("3",stack.pop());
        Assert.assertEquals("2",stack.pop());
        Assert.assertEquals("1",stack.peek());
        Assert.assertEquals("1",stack.pop());
        for (String s : stack) {
            System.out.println(s);
        }

    }
}
