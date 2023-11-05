package com.yq.binarytree;

import java.util.Arrays;

/**
 * @author :
 * @description : 根据前序、中序遍历还原二叉树 或 根据中序、后续遍历还原二叉树
 * @createTime : 2023/10/28 16:55
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */
public class TreeRestore {

    public static void main(String[] args) {
        Integer[] preArray = {10, 9, 8, 7, 6, 5, 4, 3, 2};
        Integer[] inArray = {8, 9, 7, 10, 5, 6, 3, 4, 2};
        Integer[] postArray = {8, 7, 9, 5, 3, 2, 4, 6, 10};
        TreeNode<Integer> restore = restore(preArray, inArray);
        TreeTraversal1.preOrder(restore);
    }

    /**
     * <p>
     * Integer[] preArray = {10, 9, 8, 7, 6, 5, 4, 3, 2};
     * Integer[] inArray = {8, 9, 7, 10, 5, 6, 3, 4, 2};
     * 算法解析：
     *      - 前序遍历结果可以得到根节点为preArray[0] = 10
     *      - 中序遍历结果可以得到左子树和右子树，在配合前序遍历结果得到二叉树
     *                                中                     前
     *          ·左子树（根节点左边）： 8, 9, 7,               9, 8, 7
     *          ·右子树（根节点右边）： 5, 6, 3, 4, 2         6, 5, 4, 3, 2
     * </p>
     *
     * 根据前序、中序遍历还原二叉树
     *
     * @param preArray 前序遍历结果
     * @param inArray  中序遍历结果
     * @return 返回二叉树根节点
     */
    public static TreeNode<Integer> restore(Integer[] preArray, Integer[] inArray) {
        if(preArray.length == 0){
            return null;
        }
        Integer rootValue = preArray[0];
        TreeNode<Integer> root = new TreeNode<>(rootValue);
        for(int i = 0;i<inArray.length;i++){
            if(inArray[i] == rootValue){
                Integer[] inLeft = Arrays.copyOfRange(inArray,0,i);
                Integer[] inRight = Arrays.copyOfRange(inArray,i+1,inArray.length);
                Integer[] preLeft = Arrays.copyOfRange(preArray,1,i+1);;
                Integer[] preRight =Arrays.copyOfRange(preArray,i+1,preArray.length);;

                root.left = restore(preLeft,inLeft);
                root.right = restore(preRight,inRight);
                break;
            }
        }
        return root;
    }

    /**
     * 根据中序、后续遍历还原二叉树
     *
     * @param inArray   中序遍历结果
     * @param postArray 后序遍历结果
     * @return 返回二叉树根节点
     */
    public static TreeNode<Integer> restore2(Integer[] inArray, Integer[] postArray) {
        return null;
    }
}
