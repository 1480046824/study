package com.yq.linked;

import org.junit.Test;

/**
 * 自定义单链表测试
 */
public class SingleLinkedListTest {
    @Test
    public void test(){
        SingleLinkedList list = new SingleLinkedList();
            list.addLast(1);
            list.addLast(2);
            list.addLast(3);
            list.addLast(5);
            list.addLast(6);
            list.addFirst(0);
            list.add(4,4);
            /*list.add(6,6);*/
            //测试遍历：Consumer形式
            list.loop((value) -> {
                System.out.println("节点："+value);
            });
            //测试遍历：迭代器形式
            for (Integer integer : list) {
                 System.out.print(integer);
        }
            //测试遍历：递归形式
            list.loop2();
    }

    @Test
    public void reverse1Test(){
        SingleLinkedList list = new SingleLinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(5);
        list.addLast(6);
        list.addFirst(0);
        list.add(4,4);
        list.loop((v) -> {
            System.out.print(v);
        });
        list.reverse1(list);
        list.loop((v) -> {
            System.out.print(v);
        });
    }
    @Test
    public void reverse2Test(){
        SingleLinkedList list = new SingleLinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(5);
        list.addLast(6);
        list.addFirst(0);
        list.add(4,4);
        list.loop((v) -> {
            System.out.print(v);
        });
        System.out.println("");
        SingleLinkedList list2 = list.reverse2(list);
        list2.loop((v) -> {
            System.out.print(v);
        });
    }

    @Test
    public void reverse3Test(){
        SingleLinkedList list = new SingleLinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(5);
        list.addLast(6);
        list.addFirst(0);
        list.add(4,4);
        list.loop((v) -> {
            System.out.print(v);
        });
        System.out.println("");
        SingleLinkedList list2 = list.reverse3(list);
        list2.loop((v) -> {
            System.out.print(v);
        });
    }

    @Test
    public void mergeLinkedListTest(){
        SingleLinkedList list = new SingleLinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(5);
        list.addLast(6);
        SingleLinkedList list2 = new SingleLinkedList();
        list2.addLast(0);
        list2.addLast(3);
        list2.addLast(4);
        list2.addLast(7);
        SingleLinkedList merge = list.mergeLinkedList(list, list2);
        merge.loop((v) ->{
            System.out.print(v);
        });

    }

}
