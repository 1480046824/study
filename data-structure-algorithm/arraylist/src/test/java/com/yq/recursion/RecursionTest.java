package com.yq.recursion;

import org.junit.Assert;
import org.junit.Test;

public class RecursionTest {

    @Test
    public void test1(){
         /**
         * 测试递归 阶乘
         */
        int n = 3;
        int factorial = Recursion.factorial(n);
        System.out.println(n+"阶乘结果为："+factorial);
        /**
         * 测试阶乘 冒泡法排序
         */
        int[] a = {6,7,5,9,0,2};
        Recursion.bubble(5,a);
        /**
         * 测试阶乘 冒泡法排序
         */
        int[] b = {6,7,5,9,0,2};
        Recursion.bubble1(5,b);
        /**
         * 通过递归实现 字符串反序输出
         */
        Recursion recursion = new Recursion();
        String str = "abcdefg";
        recursion.stringAntithesis(str);
        /**
         * 通过递归实现 插入排序
         */
        int[] c = {2,3,4,5,1,6};
        int[] expect = {1,2,3,4,5,6};
        Recursion.insertSort(c,4);
        Assert.assertArrayEquals(expect,c);
    }
}
