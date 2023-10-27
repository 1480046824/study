package com.yq.array;


import java.util.Iterator;
import java.util.function.Consumer;


/*
 *
 * 自定义动态数组
 * <p>
 * 添加元素
 * <p>
 * 插入元素
 * <p>
 * 遍历数组: for循环形式
 * <p>
 * 遍历数组：迭代器形式
 * <p>
 * 扩容
 */

public class DynamicArrayList implements Iterable<Integer> {
    //初始数组
    private int[] elementData = {};
    //数组列表大小
    private int size = 0;
    //容量
    private int capacity = 10;


    /**
     * 添加元素
     */

    public int add(int value) {
        //扩容
        ensureCapacityInternal();
        //添加元素
        elementData[size++] = value;
        return value;
    }


    /*
     *
     * 插入元素*/


    public int insert(int index, int value) {
        //扩容
        ensureCapacityInternal();
        //添加元素
        int[] newElementData = elementData;
        System.arraycopy(newElementData, 0, newElementData, 0, index + 1);
        System.arraycopy(elementData, index, newElementData, index + 1, elementData.length - index - 1);
        elementData = newElementData;
        elementData[index] = value;
        size++;
        return value;
    }


    /**
     * 遍历数组: for循环形式
     */


    public void loop(Consumer<Integer> consumer) {
        for (int i = 0; i < size; i++) {
            consumer.accept(elementData[i]);
        }

    }


    /*
     *
     * 遍历数组：迭代器形式
     */

    @Override
    public Iterator<Integer> iterator() {

        return new Iterator<Integer>() {
            int i = 0;

            //判断有没有下一个元素
            @Override
            public boolean hasNext() {
                return i < size;
            }

            //返回当前元素，并移动到下一个元素
            @Override
            public Integer next() {
                return elementData[i++];
            }
        };
    }


    /**
     * 扩容
     */
    private void ensureCapacityInternal() {
        if (elementData.length == 0) {
            //初始化数组
            elementData = new int[capacity];
        }
        //扩容
        if (size >= capacity) {
            capacity += capacity >>> 1;
            int[] newElementData = new int[capacity];
            System.arraycopy(elementData, 0, newElementData, 0, elementData.length);
            elementData = newElementData;
        }
    }
}





