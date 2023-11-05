package com.yq.binarytree;

import java.util.LinkedList;
import java.util.Queue;

/**
 * <p>
 *    二叉树求最大深度：
 *      - 通过层序遍历的层数求最大深度
 *      - 通过后续遍历维护的栈求最大深度（循环实现）
 *      - 通过后续遍历求最大深度（递归实现）
 * </p>
 *
 * @author :
 * @description : 二叉树求最大深度
 * @createTime : 2023/10/28 12:57
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class TreeMaxDepth {

    public static void main(String[] args) {
        TreeNode<Integer> tn = new TreeNode<>(new TreeNode<Integer>(new TreeNode<Integer>(new TreeNode<Integer>(new TreeNode<Integer>(8),8,null),8,null), 9, new TreeNode<Integer>(7))
                , 10
                , new TreeNode<Integer>(new TreeNode<Integer>(5), 6, new TreeNode<Integer>(new TreeNode<Integer>(3), 4, new TreeNode<Integer>(2))));
        System.out.println("       10");
        System.out.println("     /   \\");
        System.out.println("    9     6");
        System.out.println("   / \\   / \\");
        System.out.println("  8   7  5   4");
        System.out.println("  /           /  \\");
        System.out.println(" 8           3    2");
        System.out.println(" /  ");
        System.out.println("8  ");

        System.out.println("最大层数："+maxDepth(tn));
        System.out.println("最大层数："+maxDepth1(tn));
        System.out.println("最大层数："+maxDepth2(tn));
    }
    /**
     * 求最大深度（递归实现）
     * @param root 根节点
     * @return 二叉树最大深度
     */
    public static int maxDepth(TreeNode<Integer> root){
        if(root == null){
            return 0;
        }
        return Math.max(maxDepth(root.left),maxDepth(root.right)) + 1;
    }
    /**
     * 求最大深度（循环实现）
     * @param node 根节点
     * @return 二叉树最大深度
     */
    public static int maxDepth1(TreeNode<Integer> node){
        LinkedList<TreeNode<Integer>> stack = new LinkedList<>();
        TreeNode<Integer> lastStackNode = null; //最后一次出栈的元素
        int depth = 0;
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
                    depth= Math.max(stack.size(),depth);
                    lastStackNode = stack.poll();
                }else if (parent.right == lastStackNode){
                    //右子节点处理完成

                    lastStackNode = stack.poll();
                }else{
                    //处理右子节点
                    /*System.out.println("    中序："+ parent.value);*/
                    node = parent.right;
                }
            }
        }
        return depth;
    }
    /**
     * 求最大深度（层序遍历实现）
     * @param root 根节点
     * @return 二叉树最大深度
     */
    public static int maxDepth2(TreeNode<Integer> root){
        Queue<TreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);
        int depth = 0;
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
            depth++;
        }
        return depth;
    }
}
