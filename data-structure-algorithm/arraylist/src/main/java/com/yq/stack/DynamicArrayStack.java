package com.yq.stack;

import java.util.Iterator;

/**
 * @author :
 * @description : 基于动态数组的栈
 * @createTime : 2023/10/15 14:03
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class DynamicArrayStack<E> implements Stack<E>,Iterable<E>{
    private int tail;  //指针
    private E[] elementData; //初始数组
    private int size; //元素个数
    private int capacity = 10;  //容量

    /**
     * 扩容
     */
    @SuppressWarnings("all")
    private void ensureCapacityInternal() {
        if (elementData == null) {
            //初始化数组
            elementData = (E[]) new Object[capacity];
        }
        //扩容
        if (size >= capacity) {
            capacity += capacity >>> 1;
            E[] newElementData = (E[])new Object[capacity];
            System.arraycopy(elementData, 0, newElementData, 0, elementData.length);
            elementData = newElementData;
        }
    }

    @Override
    public boolean push(E value) {
        ensureCapacityInternal();
        elementData[tail++] = value;
        size++;
        return true;
    }

    @Override
    public E pop() {
        if(isEmpty()){
            return null;
        }
        size--;
        return elementData[--tail];
    }

    @Override
    public E peek() {
        if(isEmpty()){
            return null;
        }
        return  elementData[tail - 1];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return false;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            int p ;
            //判断有没有下一元素
            @Override
            public boolean hasNext() {
                return p < size;
            }
            //返回当前元素，并移动到下一个元素
            @Override
            public E next() {
                E value = elementData[p++];
                return value;
            }
        };
    }
}
