package com.yq.linked;

import java.util.Iterator;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * 自定义单链表
 */
public class SingleLinkedList implements Iterable<Integer> {
    private Node first; //头指针

    //节点
    private static class Node {
        int value; //节点值
        Node next; //指向下一节点指针

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    /**
     * 列表的开头插入指定的元素
     */
    public void addFirst(int value) {
        first = new Node(value, first);
    }

    /**
     * 列表的尾部添加数据
     */
    public void addLast(int value) {
        if (first == null) {
            addFirst(value);
            return;
        }
        //获取尾节点
        Node last = findLast();
        //添加
        last.next = new Node(value, null);
    }

    /**
     * 移除头节点
     * @return
     */
    public int removeFirst(){
        Node f = first;
        //获取头节点下一节点
        Node f2 = first.next;
        //移除头节点
        first = f2;
        return f.value;
    }
    /**
     * 移除尾节点
     * @return
     */
    public  int removeLast(){
        //获取尾节点
        Node p;
        Node p1 = null;
        for (p = first; p.next != null;p1 = p,p = p.next) {

        }
        if(p1 == null){
          removeFirst();
        }
        //移除尾节点
        p1.next = null;
        return p.value;
    }

    private Node findLast() {
        Node p;
        for (p = first; p.next != null; p = p.next) {

        }
        return p;
    }

    /**
     * 添加元素
     */
    public void add(int value, int index) {
        if (index == 0) {
            addFirst(value);
            return;
        }
        //找不到
        if (get(index - 1) == null) {
            throw new IllegalArgumentException(String.format("index [%d] 不合法%n", index));
        }
        Node oldNode = get(index - 1);
        Node newNode = new Node(value, oldNode.next);
        oldNode.next = newNode;

    }

    /**
     * 遍历链表：递归形式
     */
    public void loop2() {
        recursion(first);
    }

    private void recursion(Node p) {
        System.out.println(p.value);
        if (p.next != null) {
            recursion(p.next);
        }
    }

    /**
     * 遍历链表：for循环形式
     *
     * @param
     */
    public void loop(Consumer<Integer> consumer) {
        int i = 0; //索引
        for (Node p = first; p != null; p = p.next, i++) {
            consumer.accept(p.value);
        }
    }

    /**
     * 遍历链表：迭代器形式
     */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            Node p = first;

            //判断有没有下一元素
            @Override
            public boolean hasNext() {
                return p != null;
            }

            //返回当前元素，并移动到下一个元素
            @Override
            public Integer next() {
                int v = p.value;
                p = p.next;
                return v;
            }
        };
    }

    /**
     * 根据索引获取节点
     */
    public Node get(int index) {
        int i = 0; //索引
        for (Node p = first; p.next != null; p = p.next, i++) {
            if (i == index) {
                return p;
            }
        }
        //没找到
        return null;
    }

    /**
     * 反转单项链表(5种方法)
     * <p>
     * reverse1:用面向过程的思维从链表每次拿到第二个节点，将其从链表断开，插入头部，直到为null结束;
     * reverse2:用面向过程的思维从旧链表的头不断的向新链表的头搬移
     * reverse3：用面向对象的思维从旧链表的头不断向新链表的头搬移
     * reverse4: 用递归反转链表
     * </p>
     */
    public SingleLinkedList reverse1(SingleLinkedList oldNode) {
        Node o1 = oldNode.first;
        Node o2 = o1.next;
        Node o3 = null;
        Node o4 = null;
        while (o1.next != null) {
            o2 = o1.next;
            o3 = o2.next;
            o4 = oldNode.first;
            //将旧链表第二个节点移到链表头部
            oldNode.first = o2;
            o2.next = o4;
            o1.next = o3;
        }
        return oldNode;
    }
    public SingleLinkedList reverse2(SingleLinkedList oldList) {
        Node o1 = oldList.first;
        SingleLinkedList newList = new SingleLinkedList();
        while(oldList.first != null){
            o1 = oldList.first;
            Node o2 = o1.next;
            Node n1 = newList.first;
            //从旧链表的头不断的向新链表的头搬移
            newList.first = o1;
            newList.first.next = n1;
            oldList.first = o2;
        }
        return newList;
    }
    public SingleLinkedList reverse3(SingleLinkedList oldList){
        SingleLinkedList newList = new SingleLinkedList();
        //从旧链表的头不断向新链表的头搬移
        while(oldList.first !=  null){
            int i = oldList.removeFirst();
            newList.addFirst(i);
        }
    return newList;
    }

    /**
     * 根据值删除节点（循环和递归）
     */

    /**
     * 删除倒数节点
     */

    /**
     * 有序链表去重(循环和递归)
     */

    /**
     * 有序链表删重（循环和递归）
     */

    /**
     * 合并有序链表：根据值判断选择哪个节点加入mergeList，当有一个链表到末尾时直接将另一个链表剩余部分直接加入到mergeList尾部；
     * @param l1 要合并的链表1
     * @param l2 要合并的链表2
     * @return 返回合并好的新链表
     */
    public  SingleLinkedList mergeLinkedList(SingleLinkedList l1,SingleLinkedList l2){
        Node p1 = l1.first;
        Node p2 = l2.first;
        SingleLinkedList mergeList = new SingleLinkedList();
        //据值判断选择哪个节点加入mergeList，合并链表
        while(p1 != null && p2 != null){
            if (p1.value >= p2.value){
                //将p2链接到merge上
                if(mergeList.first == null){
                    mergeList.first = p2;
                    p2 = p2.next;
                    mergeList.first.next = null;

                }else{
                    Node last = mergeList.findLast();
                    last.next = p2;
                    p2 = p2.next;
                    last.next.next = null;
                }
            }else{
                //将p1连接到merge上
                if(mergeList.first == null){
                    mergeList.first = p1;
                    p1 = p1.next;
                    mergeList.first.next = null;
                }else {
                    Node last = mergeList.findLast();
                    last.next = p1;
                    p1 = p1.next;
                    last.next.next = null;
                }
            }
        }
        //将链表剩余部分直接加入到mergeList尾部
        if (p1 == null){
            findLast().next = p2;
        }else {
            findLast().next = p1;
        }
        return mergeList;
    }
    /**
     * 查找链表中间节点
     */

    /**
     * 判断回文链表
     */

    /**
     * 判断链表是否成环
     */
    Scanner scanner = new Scanner(System.in);
    Integer str = scanner.nextInt();
}
