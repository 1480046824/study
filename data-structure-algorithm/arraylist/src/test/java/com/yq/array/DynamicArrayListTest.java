package com.yq.array;

import org.junit.Test;

/**
 * 动态数组测试类
 */
public class DynamicArrayListTest {
    /**
     * 测试添加元素
     */
    @Test
    public void testAdd(){
        DynamicArrayList dynamicArrayList = new DynamicArrayList();
        dynamicArrayList.add(0);
        dynamicArrayList.add(1);
        dynamicArrayList.add(2);
        dynamicArrayList.add(3);
        dynamicArrayList.add(4);
        dynamicArrayList.insert(2,6);
        //测试遍历：Consumer形式
        dynamicArrayList.loop((value) -> {
            System.out.println(value);
        });
        System.out.println("//-----------------------///");
        //测试遍历：迭代器模式
        for (Integer integer : dynamicArrayList) {
            System.out.print(integer);
        }
    }
}
