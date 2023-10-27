package com.yq.queue;

import java.util.Iterator;

/**
 * <p>
 *     环形数组实现二（用size记录队列内元素个数，并通过逻辑运算优化算法）
 *       求模运算：如果除数是2^那么被除数后n位即为余数（模）即 ：与2^n-1按位与
 *       求离capacity最近，比capacity大的 2^n:
 *          - 方法一： 1 << ((int) (Math.log10(capacity - 1) / Math.log10(2)) + 1)
 *          - 方法二：
 *              c-=1;
 *              c|=c>>1;
 *              c|=c>>2;
 *              c|=c>>4;
 *              c|=c>>8;
 *              c|=c>>16;
 *              c+=1;
 *       下标计算:(index + step) & (length -1)
 *          - index:当前指针位置
 *          - step:前进步数
 *          - length(length必须为2^n)：数组长度
 * </p>
 *

 * @author :
 * @description : 基于环形数组的队列
 * @createTime : 2023/10/14 17:37
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class ArrayQueue2<E> implements Queue<E>,Iterable<E>{
    private int head = 0; //头指针
    private int tail = 0; //尾指针
    private int size; //元素个数
    private E[] array;

    @SuppressWarnings("all")
    public ArrayQueue2(int capacity) {
        //保证capacity为2^n
        capacity =1 << ((int) (Math.log10(capacity - 1) / Math.log10(2)) + 1);

        array = (E[]) new Object[capacity];
    }

    @Override
    public boolean offer(E value) {
        if(isFull()){
            return false;
        }
        //计算新加入节点位置并赋值
        array[tail] = value;
        tail = (tail+1) & (array.length -1);
        size++;
        return true;
    }

    @Override
    public E poll() {
        if(isEmpty()){
            return null;
        }
        E value = array[head];
        head = (head+1)& (array.length -1);
        size--;
        return value;
    }

    @Override
    public E peek() {
        if(isEmpty()){
            return null;
        }
        return array[head];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == array.length;
    }


    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            int count ;
            int p = head;
            //判断有没有下一元素
            @Override
            public boolean hasNext() {
                if(isEmpty()){
                    return false;
                }
                return count < size;
            }
            //返回当前元素，并移动到下一个元素
            @Override
            public E next() {
                if(isEmpty()){
                    return null;
                }
                E  value = array[p];
                p = (p+1)& (array.length -1);
                count++;
                return value;
            }
        };
    }
}
