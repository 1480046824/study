package com.yq.binarytree;

/**
 * 深度优先遍历（递归实现）
 */
public class TreeTraversal1 {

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
        //前序遍历
        System.out.print("前序遍历: ");
        preOrder(tn);
        //中序遍历
        System.out.println("");
        System.out.print("中序遍历: ");
        inOrder(tn);
        //后序遍历
        System.out.println("");
        System.out.print("后序遍历: ");
        postOrder(tn);
    }

    /**
     * 前序遍历
     * @param node 根节点
     */
    public static void preOrder(TreeNode<Integer> node){
        if(node == null){
            return;
        }
        System.out.print(node.value+ " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    /**
     * 中序遍历
     * @param node 根节点
     */
    public static void inOrder(TreeNode<Integer> node){
        if(node == null){
            return;
        }
        inOrder(node.left);
        System.out.print(node.value+ " ");
        inOrder(node.right);
    }

    /**
     * 后序遍历
     * @param node 根节点
     */
    public static void postOrder(TreeNode<Integer> node){
        if(node == null){
            return;
        }
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.value+ " ");
    }
}
