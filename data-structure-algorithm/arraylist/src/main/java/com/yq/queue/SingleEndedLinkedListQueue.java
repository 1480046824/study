package com.yq.queue;

import java.util.Iterator;
import java.util.function.Consumer;

/**
 * @author :
 * @description : 基于单向环形带哨兵链表实现的单端队列
 * @createTime : 2023/10/14 13:31
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class SingleEndedLinkedListQueue<E> implements Queue<E>,Iterable<E>{
    private final Node<E> head = new Node<>(null,null); //头指针
    private Node<E> tail = head; //尾指针
    private int size; //节点个数
    private int capacity = Integer.MAX_VALUE; //容量

    {
        tail.next = head;
    }
    public SingleEndedLinkedListQueue(int capacity) {
        this.capacity = capacity;
    }
    public SingleEndedLinkedListQueue() {
    }

    private static class Node<E> {
        Node<E> next; //指向下一节点指针
        E value; //节点值

        //节点
        public Node(E value) {
            this.value = value;
        }

        public Node(Node<E> next, E value) {
            this.next = next;
            this.value = value;
        }
    }

    /**
     * 将指定的元素插入到队列
     * @param value 插入队列的值
     * @return 返回true则添加成功 返回false则添加失败
     */
    @Override
    public boolean offer(E value) {
        if(isFull()){
            return false;
        }
        //向链表尾部插入节点
        Node<E> tailNode = tail;
        Node<E> newNode = new Node<>(head, value);
        tailNode.next = newNode;
        tail = newNode;
        size++;
        return true;
    }

    /**
     * 获取并移除这个队列的头部的值;
     * @return 获取成功返回节点的值，获取失败返回null
     */
    public E poll() {
        if(isEmpty()){
            return null;
        }
        //从链表头部获取节点并移除
        Node<E> first = head.next;
        head.next = first.next;
        size--;
        return first.value;
    }

    /**
     * 获取队列头部的值但不移除
     * @return 获取成功返回头部节点的值，获取失败返回null；
     */
    @Override
    public E peek() {
        if(isEmpty()){
            return null;
        }
        //从链表头部获取节点并移除
        Node<E> first = head.next;
        return first.value;
    }
    /**
     * 判断队列是否为空
     * @return 返回true则队列为空，返回false则队列不为空
     */
    public boolean isEmpty(){
        return head == tail;
    }

    /**
     * 判断队列是否满
     * @return 满返回true，没满返回false
     */
    @Override
    public boolean isFull() {
        return size == capacity;
    }

    /**
     * 遍历队列
     * @param consumer Consumer函数式接口
     */
    public void loop(Consumer<E> consumer){
        for (Node<E> p = head.next; p != head; p = p.next) {
            consumer.accept(p.value);
        }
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
                return p != head;
            }
            //返回当前元素，并移动到下一个元素
            @Override
            public E next() {
                E value = p.value;
                p = p.next;
                return value;
            }
        };
    }
}
