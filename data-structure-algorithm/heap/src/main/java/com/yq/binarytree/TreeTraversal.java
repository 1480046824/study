package com.yq.binarytree;

import java.util.LinkedList;

/**
 * <p>
 *     二叉树的遍历:
 *      广度优先遍历(Breadth-first order)：
 *          - 层次遍历：只需按层次遍历即可
 *      深度优先遍历(Depth-first order)：
 *          - 前序遍历(pre-order):根结点 ---> 左子树 ---> 右子树
 *          - 中序遍历(in-order):左子树---> 根结点 ---> 右子树
 *          - 后序遍历(post-order):左子树 ---> 右子树 ---> 根结点
 * </p>
 * @description 深度优先遍历(循环实现)
 */
public class TreeTraversal {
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

        depthFirstOrder(tn);
    }

    /**
     * 前序、中、后序遍历
     * @param node 根节点
     */
    public static void depthFirstOrder(TreeNode<Integer> node){
        LinkedList<TreeNode<Integer>> stack = new LinkedList<>();
        TreeNode<Integer> lastStackNode = null; //最后一次出栈的元素
        while(node != null || !stack.isEmpty() ){
            if(node != null){
                //入栈:将当前节点入栈为回溯做准备
                stack.addFirst(node);
               /* System.out.println("前序："+ node.value);*/
                node = node.left;
            }else{
                //将获取栈顶元素
                TreeNode<Integer> parent = stack.peek();
                if(parent.right == null){
                    //没有右子节点
                   /* System.out.println("    中序："+ parent.value);*/
                    lastStackNode = stack.poll();
                    System.out.println("  后序："+ parent.value);
                }else if (parent.right == lastStackNode){
                    //右子节点处理完成
                    lastStackNode = stack.poll();
                    System.out.println("  后序："+ parent.value);
                }else{
                    //处理右子节点
                    /*System.out.println("    中序："+ parent.value);*/
                    node = parent.right;
                }
            }
        }
    }

}
