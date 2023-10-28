package com.yq.binarytree;

/**
 * <p>
 *     二叉树的两种实现：
 *          - 基于节点的实现
 *          - 基于数组的实现 eg:堆(com.yq.heap.Heap)
 * </p>
 * 二叉树：基于节点的实现
 */
public class TreeNode<E> {
    public  TreeNode<E> left; //左孩子节点
    public  final E value; //值
    public TreeNode<E> right; //右孩子节点


    public TreeNode(E value) {
        this.value = value;
    }

    public TreeNode(TreeNode<E> left, E value, TreeNode<E> right) {
        this.left = left;
        this.value = value;
        this.right = right;
    }

    @Override
    public String toString() {
        return "TreeNode{" +
                "left=" + left +
                ", value=" + value +
                ", right=" + right +
                '}';
    }
}
