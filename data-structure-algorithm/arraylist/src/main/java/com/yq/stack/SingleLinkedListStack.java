package com.yq.stack;

import java.util.Iterator;

/**
 * @author :
 * @description : 基于哨兵单向链表实现的栈
 * @createTime : 2023/10/15 12:42
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class SingleLinkedListStack<E> implements Stack<E>,Iterable<E>{
    private Node<E> head = new Node<>(null,null); //指针
    private  int capacity = Integer.MAX_VALUE; //容量
    private int size; //元素个数

    public SingleLinkedListStack() {
    }

    public SingleLinkedListStack(int capacity) {
        this.capacity = capacity;
    }

    private static class Node<E>{
        E value; //节点值
        Node<E> next; //指向下一节点的指针

        public Node(E value) {
            this.value = value;
        }

        public Node(E value, Node<E> next) {
            this.value = value;
            this.next = next;
        }
    }

    @Override
    public boolean push(E value) {
        if(isFull()){
            return false;
        }
        Node<E> first = head.next;
        head.next = new Node<E>(value,first);
        size++;
        return true;
    }

    @Override
    public E pop() {
        if(isEmpty()){
            return null;
        }
        Node<E> first = head.next;
        head.next = first.next;
        size--;
        return first.value;
    }

    @Override
    public E peek() {
        if(isEmpty()){
            return null;
        }
        return head.next.value;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == capacity;
    }
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Node<E> p = head.next;
            //判断有没有下一元素
            @Override
            public boolean hasNext() {
                if(isEmpty()){
                    return false;
                }
                return p != null;
            }
            //返回当前元素，并移动到下一元素
            @Override
            public E next() {
                E value = p.value;
                p = p.next;
                return value;
            }
        };
    }
}
