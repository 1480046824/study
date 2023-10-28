package com.yq.binarytree;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @Classname TreeTraversal2
 * @Description 广度优先遍历(循环实现)
 * @Date 2023/10/27 13:52
 * @Created by Administrator
 */
public class TreeTraversal2 {
    public static void main(String[] args) {
        TreeNode<Integer> tn = new TreeNode<>(new TreeNode<Integer>(new TreeNode<Integer>(8), 9, new TreeNode<Integer>(7))
                , 10
                , new TreeNode<Integer>(new TreeNode<Integer>(5), 6, new TreeNode<Integer>(new TreeNode<Integer>(3), 4, new TreeNode<Integer>(2))));
        System.out.println("       10");
        System.out.println("     /   \\");
        System.out.println("    9     6");
        System.out.println("   / \\   / \\");
        System.out.println("  8   7  5   4");
        System.out.println("            /  \\");
        System.out.println("           3    2");

        breadthFirstOrder(tn);

    }

    /**
     * 层级遍历
     * @param root 根节点
     */
    public static void breadthFirstOrder(TreeNode<Integer> root){
        Queue<TreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);
        //遍历当前行所有元素
        while(!queue.isEmpty()){
            int size = queue.size();
            //添加下一行所有元素
            for(int i = 0; i< size; i++) {
                TreeNode<Integer> parent = queue.poll();
               /* System.out.print(parent.value + " ");*/
                if (parent.left != null) {
                    queue.offer(parent.left);
                }
                if (parent.right != null) {
                    queue.offer(parent.right);
                }
            }
           /* System.out.println("");*/
        }
    }

}