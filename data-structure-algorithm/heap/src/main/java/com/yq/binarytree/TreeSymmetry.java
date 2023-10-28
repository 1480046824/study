package com.yq.binarytree;

import org.omg.CORBA.INTERNAL;

/**
 * @Classname TreeSymmetry
 * @Description 检查二叉树是否对称
 * @Date 2023/10/27 15:27
 * @Created by Administrator
 */
public class TreeSymmetry {

    /**
     *  检查二叉树是否对称
     * @param left 左节点
     * @param right 右节点
     * @return 返回true则二叉树对称，返回false则二叉树不对称
     */
    public static boolean check(TreeNode<Integer> left, TreeNode<Integer> right) {
        if (left == null && right == null) {
            //当左右节点都为null则对称
            return true;
        }
        if (left == null || right == null) {
            //当左节点为null、右节点不为null或右节点为null、左节点不为null则不对称
            return false;
        }
        if (!right.value.equals(left.value)) {
            //当前左右节点不相等则不对称
            return false;
        }
        return check(left.left, right.right) && check(left.right, right.left);
    }
}
