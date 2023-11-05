package com.yq.binarytree;

/**
 * @author :
 * @description : 反转二叉树
 * @createTime : 2023/10/28 16:35
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class TreeReversal {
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
        TreeTraversal1.preOrder(tn);
        reversal(tn);
        System.out.println("");
        TreeTraversal1.preOrder(tn);
    }

    /**
     * 反转二叉树
     * @param root 根节点
     */
    public static void reversal(TreeNode<Integer> root){
        if(root.left == null && root.left == null){
            return;
        }
        TreeNode<Integer> swap = root.left;
        root.left = root.right;
        root.right = swap;
        reversal(root.left);
        reversal(root.right);
    }
}
