package com.yq.queue;

/**
 * @author :
 * @description : 优先级队列：基于有序数组的实现（存储时按照优先级排序）
 * @createTime : 2023/10/21 19:20
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class PriorityQueue1<E extends Priority> implements Queue<E>{
    private Priority[] elementData; //数组
    private int capacity = 10; //容量
    private int size; //元素个数

    public PriorityQueue1() {
    }

    public PriorityQueue1(int capacity) {
        this.capacity = capacity;
    }

    /**
     * 扩容
     */
    private void ensureCapacityInternal() {
        if (elementData == null || elementData.length == 0) {
            //初始化数组
            elementData = (Priority[])new Object[capacity];
        }
        //扩容
        if (size >= capacity) {
            capacity += capacity >>> 1;
            Priority[] newElementData = (Priority[])new Object[capacity];
            System.arraycopy(elementData, 0, newElementData, 0, elementData.length);
            elementData = newElementData;
        }
    }

    @Override
    public boolean offer(E e) {
        //扩容
        ensureCapacityInternal();
        //按照优先级插入元素
        insert(e);
        return false;
    }

    private void insert(E e) {
//        if( i >= 0 && elementData[1].priority);
    }

    @Override
    public E poll() {
        return null;
    }

    @Override
    public E peek() {
        return null;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public boolean isFull() {
        return false;
    }
}
