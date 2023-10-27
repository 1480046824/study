package com.yq.linked;

import java.util.Iterator;

/**
 * 自定义双链表（哨兵）
 */
public class DoubleLinkedList implements Iterable<Integer>{
    //头哨兵
    private Node head;
    //尾哨兵
    private Node tail;

    public DoubleLinkedList() {
        head = new Node(null,666,null);
        tail = new Node(null,666,null);
        head.next = tail;
        tail.previous = head;
    }

    //节点
    private static class Node{
        //上一指针
        Node previous;
        //值
        int value;
        //下一指针
        Node next;

        public Node(Node previous, int value, Node next) {
            this.previous = previous;
            this.value = value;
            this.next = next;
        }
    }

    /**
     * 添加到头节点
     */
    public void addFirst(int value){
        Node newNode = new Node(head, value, head.next);
        Node oldNode = head.next;
        head.next = newNode;
        oldNode.previous = newNode;
    }
    /**
     * 添加到尾节点
     */
    public void addLast(int value){
        Node newNode = new Node(tail.previous, value, tail);
        Node oldNode = tail.previous;
        oldNode.next = newNode;
        tail.previous = newNode;
    }
    /**
     * 根据索引插入
     */
    public void insert(int index, int value){
        Node node = findNode(index-1);
        if(node == null){
            throw new IllegalArgumentException(String.format("index [%d] 不合法%n",index));
        }
        Node newNode = new Node(node, value, node.next);
        node.next = newNode;
        node.next.previous = newNode;
    }
    /**
     * 获取节点
     */
    public Node findNode(int index){
        int i = 0;
        for(Node p = head; p != null; p = p.next,i++){
            if(index == i){
                return p;
            }
        }
        return null;
    }
    /**
     * 根据索引获取节点值
     */
    public Integer get(Integer index){
     return null;
    }
    /**
     * 遍历：for循环形式
     */
    public void loop(){}
    /**
     * 遍历：迭代器模式
     */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            @Override
            public boolean hasNext() {
                return false;
            }

            @Override
            public Integer next() {
                return null;
            }
        };
    }
    /**
     * 遍历：递归形式
     */
    public void loop2(){

    }
    /**
     * 根据索引删除节点
     * 根据索引删除节点
     */
    public void remove(){

    }
}
