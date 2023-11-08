package com.yq.binarytree.search;

import ch.qos.logback.core.net.SyslogOutputStream;
import org.junit.jupiter.api.Test;

import java.util.List;


/**
 * @CLassName :   BinarySearchTreeTest
 * @description : 二叉搜索树测试类
 * @Date :  2023/11/5 11:35
 * @Created BxSmecta
 */
public class BinarySearchTreeTest {
    // 测试get（）、put（）方法
    @Test
    public void getTest(){
        BinarySearchTree<Integer, Integer> tree = new BinarySearchTree<>();
        /*
                        5
                       /  \
                      3    10
                     / \   /\
                    2   4 8   13
                   /         /
                  1         11
                             \
                              12
         */
        tree.put(5,5);
        tree.put(3,3);
        tree.put(4,4);
        tree.put(2,2);
        tree.put(1,1);
        tree.put(10,10);
        tree.put(13,13);
        tree.put(11,11);
        tree.put(8,8);
        tree.put(12,12);
/*        System.out.println(tree.get(5));
        System.out.println(tree.get(3));
        System.out.println(tree.get(4));
        System.out.println(tree.get(1));
        System.out.println(tree.get(11));
        System.out.println("最小值："+tree.min());
        System.out.println("最大值："+tree.max());
        System.out.println("前任值："+tree.successor(1));
        System.out.println("后任值："+tree.predecessor(12));
        System.out.println("删除节点："+tree.delete(5));*/
        List<Integer> less = tree.less(1);
        for (Integer integer : less) {
            System.out.print(integer);
        }
        System.out.println("---------------------------------");
        List<Integer> greater = tree.greater(1);
        for (Integer integer : greater) {
            System.out.print(integer+" ");
        }

        System.out.println("");
        List<Integer> between = tree.between(3, 8);
        for (Integer integer : between) {
            System.out.print(integer + " ");
        }
    }
}
