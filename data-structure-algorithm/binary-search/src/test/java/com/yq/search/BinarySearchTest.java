package com.yq.search;

import org.junit.Assert;
import org.junit.Test;

public class BinarySearchTest {
    /**
     * 判断查找到目标元素是否正确
     */
    @Test
    public void testBinarySearchBasic() {
        int[] a = {21,32,43,65,76,87,98};
        Assert.assertEquals(0,BinarySearchBasic.binarySearch(a,21));
        Assert.assertEquals(1,BinarySearchBasic.binarySearch(a,32));
        Assert.assertEquals(2,BinarySearchBasic.binarySearch(a,43));
        Assert.assertEquals(3,BinarySearchBasic.binarySearch(a,65));
        Assert.assertEquals(4,BinarySearchBasic.binarySearch(a,76));
        Assert.assertEquals(5,BinarySearchBasic.binarySearch(a,87));
        Assert.assertEquals(6,BinarySearchBasic.binarySearch(a,98));
    }
    /**
     * 判断查找空元素结果是否正确
     */
    @Test
    public void testBinarySearchBasic1(){
        int[] a = {21,32,43,65,76,87,98};
        Assert.assertEquals(-1,BinarySearchBasic.binarySearch(a,11));
        Assert.assertEquals(-1,BinarySearchBasic.binarySearch(a,42));
        Assert.assertEquals(-1,BinarySearchBasic.binarySearch(a,83));
        Assert.assertEquals(-1,BinarySearchBasic.binarySearch(a,105));
    }

    /**
     * 判断查找到目标元素是否正确
     */
    @Test
    public void testBinarySearchAlternative() {
        int[] a = {21,32,43,65,76,87,98};
        Assert.assertEquals(0,BinarySearchAlternative.binarySearch(a,21));
        Assert.assertEquals(1,BinarySearchAlternative.binarySearch(a,32));
        Assert.assertEquals(2,BinarySearchAlternative.binarySearch(a,43));
        Assert.assertEquals(3,BinarySearchAlternative.binarySearch(a,65));
        Assert.assertEquals(4,BinarySearchAlternative.binarySearch(a,76));
        Assert.assertEquals(5,BinarySearchAlternative.binarySearch(a,87));
        Assert.assertEquals(6,BinarySearchAlternative.binarySearch(a,98));
    }
    /**
     * 判断查找空元素结果是否正确
     */
    @Test
    public void testBinarySearchAlternative1(){
        int[] a = {21,32,43,65,76,87,98};
        Assert.assertEquals(-1,BinarySearchAlternative.binarySearch(a,11));
        Assert.assertEquals(-1,BinarySearchAlternative.binarySearch(a,42));
        Assert.assertEquals(-1,BinarySearchAlternative.binarySearch(a,83));
        Assert.assertEquals(-1,BinarySearchAlternative.binarySearch(a,105));
    }

    /**
     * 判断查找到目标元素是否正确
     */
    @Test
    public void testBinarySearchBalance() {
        int[] a = {21,32,43,65,76,87,98};
        Assert.assertEquals(0,BinarySearchBalance.binarySearch(a,21));
        Assert.assertEquals(1,BinarySearchBalance.binarySearch(a,32));
        Assert.assertEquals(2,BinarySearchBalance.binarySearch(a,43));
        Assert.assertEquals(3,BinarySearchBalance.binarySearch(a,65));
        Assert.assertEquals(4,BinarySearchBalance.binarySearch(a,76));
        Assert.assertEquals(5,BinarySearchBalance.binarySearch(a,87));
        Assert.assertEquals(6,BinarySearchBalance.binarySearch(a,98));
    }
    /**
     * 判断查找空元素结果是否正确
     */
    @Test
    public void testBinarySearchBalance1(){
        int[] a = {21,32,43,65,76,87,98};
        Assert.assertEquals(-1,BinarySearchBalance.binarySearch(a,11));
        Assert.assertEquals(-1,BinarySearchBalance.binarySearch(a,42));
        Assert.assertEquals(-1,BinarySearchBalance.binarySearch(a,83));
        Assert.assertEquals(-1,BinarySearchBalance.binarySearch(a,105));
    }

    /**
     * leftmost测试
     */
    @Test
    public void testBinarySearchLeftmost(){
        int[] a = {12,14,14,14,78,89};
        Assert.assertEquals(1,BinarySearchLeftmost.binarySearch(a,13));
        Assert.assertEquals(1,BinarySearchLeftmost.binarySearch(a,14));
        Assert.assertEquals(4,BinarySearchLeftmost.binarySearch(a,78));
    }
    /**
     * rightmost测试
     */
    @Test
    public void testBinarySearchRightmost(){
        int[] a = {12,14,14,14,78,89};
        Assert.assertEquals(0,BinarySearchRightmost.binarySearch(a,13));
        Assert.assertEquals(3,BinarySearchRightmost.binarySearch(a,14));
        Assert.assertEquals(4,BinarySearchRightmost.binarySearch(a,78));
    }
}
