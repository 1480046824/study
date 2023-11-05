package com.yq.binarytree.search;

import java.util.List;

/**
 * <p> 二叉搜索树
 * (1)特点:
 * - 树节点增加key属性，用来比较谁大谁小，key不可以重复、
 * - 对于任意一个树节点，它的key比左子树的key都大，同时也比右子树的key都小
 * </p>
 *
 * @description : 二叉搜索树
 * @createTime : 2023/11/5 10:09
 */
public class BinarySearchTree<K extends Comparable<K>, V> {
    private BSTNode<K, V> root; //根节点

    public BinarySearchTree() {
    }

    public BinarySearchTree(BSTNode<K, V> root) {
        this.root = root;
    }

    private static class BSTNode<K, V> {
        BSTNode<K, V> left; //左孩子节点
        K key; //键
        V value; //值
        BSTNode<K, V> right; //右孩子节点

        public BSTNode() {
        }

        public BSTNode(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public BSTNode(BSTNode<K, V> left, K key, V value, BSTNode<K, V> right) {
            this.left = left;
            this.key = key;
            this.value = value;
            this.right = right;
        }
    }

    /**
     * 根据key获取value
     *
     * @param key 当前节点对应的键
     * @return 当前节点对应的值
     */
    public V get(K key) {
        return doGet(root, key);
    }

    /**
     * 根据key获取value（循环实现）
     *
     * @param node 传入开始查找树节点
     * @param key  要查找的键
     * @return 对应节点的值
     */
    private V doGet(BSTNode<K, V> node, K key) {
        //当前树为空，则返回null
        if (node == null) {
            return null;
        }
        while (node != null) {
            if (key.compareTo(node.key) < 0) {
                //当前key小于节点key，向左走
                node = node.left;
            } else if (key.compareTo(node.key) > 0) {
                //当前key大于节点key，向右走
                node = node.right;
            } else {
                //找到节点
                return node.value;
            }
        }
        //没找到节点
        return null;
    }

    /**
     * 根据key获取value（递归实现）
     *
     * @param node 传入开始查找树节点
     * @param key  要查找的键
     * @return 对应节点的值
     */
    private V doGet1(BSTNode<K, V> node, K key) {
        //当前树为空，则返回null
        if (node == null) {
            //没找到
            return null;
        }
        if (key.compareTo(node.key) < 0) {
            //当前key小于节点key，向左走
            return doGet(node.left, key);
        } else if (key.compareTo(node.key) > 0) {
            //当前key大于节点key，向右走
            return doGet(node.right, key);
        } else {
            //找到节点
            return node.value;
        }
    }

    /**
     * 存储关键字和对应值
     *
     * @param key   关键字
     * @param value 值
     */
    public void put(K key, V value) {
        BSTNode<K, V> node = root;
        //当前树为空，创建root节点
        if (node == null) {
            root = new BSTNode<>(key, value);
            return;
        }
        //找到当前key对应存储位置
        BSTNode<K, V> parent = null;
        while (node != null) {
            if (key.compareTo(node.key) < 0) {
                parent = node;
                //当前key小于节点key，向左走
                node = node.left;
            } else if (key.compareTo(node.key) > 0) {
                parent = node;
                //当前key大于节点key，向右走
                node = node.right;
            } else {
                //相同的key直接覆盖
                node.value = value;
                return;
            }
        }
        //新增
        if (key.compareTo(parent.key) < 0) {
            parent.left = new BSTNode<>(key, value);
        } else {
            parent.right = new BSTNode<>(key, value);
        }

    }

    /**
     * 查找最小关键字对应值
     *
     * @return 返回最小关键字对应值
     */
    public V min() {
        return doMin(root);
    }

    /**
     * 查找当前节点下最最小关键字对应值
     * @param node 当前节点
     * @return 返回最小关键字对应值
     */
    private V  doMin(BSTNode<K, V> node) {
        if (node == null){
            //当前树为空返回null
            return null;
        }
        //一直向左走 直到为null
        while (node.left != null) {
            node = node.left;
        }
        return node.value;
    }

    /**
     * 查找最大关键字对应值
     *
     * @return 返回最大关键字对应值
     */
    public V max() {
       return doMax(root);
    }

    /**
     * 查找当前节点下最大关键字对应值
     * @param node 当前节点
     * @return 返回最大关键字对应值
     */
    private V doMax(BSTNode<K, V> node){
        if (node == null){
            //当前树为空返回null
            return null;
        }
        //一直向右走 直到为null
        while (node.right != null) {
            node = node.right;
        }
        return node.value;
    }
    /**
     * <P>
     *     算法解析：
     *          - 当前节点有左子树，则从左子树中找最大值
     *          - 当前节点没有左子树，则找自右而来最近的祖先
     * </P>
     *
     * 查找关键字的前驱值（前任值）
     *
     * @param key 关键字
     * @return 返回关键字前任值
     */
    public V successor(K key) {
        BSTNode<K, V> node = root;
        //当前树为空
        if (node == null) {
            return null;
        }
        //找到当前key对应位置
        BSTNode<K, V> parent = null;
        while (node != null) {
            if (key.compareTo(node.key) < 0) {
                //当前key小于节点key，向左走
                node = node.left;
            } else if (key.compareTo(node.key) > 0) {
                parent = node;
                //当前key大于节点key，向右走
                node = node.right;
            } else {
                //找到key对应的节点
                break;
            }
        }
       //返回前任值
        if(node == null){
            //没找到key对应节点返回null
            return null;
        }else{
            //找到
            if(node.left == null){
                //当前节点没有左子树，则找自右而来最近的祖先
                return parent == null ? null : parent.value;
            }else{
                //当前节点有左子树，则从左子树中找最大值
                return doMax(node.left);
            }
        }
    }

    /**
     *
     * <P>
     *     算法解析：
     *          - 当前节点有右子树，则从右子树中找最小值
     *          - 当前节点没有左子树，则找自左而来最近的祖先
     * </P>
     *
     * 查找关键字的后驱值（后任值）
     *
     * @param key 关键字
     * @return 返回字的后驱值
     */
    public V predecessor(K key) {
        BSTNode<K, V> node = root;
        //当前树为空
        if (node == null) {
            return null;
        }
        //找到当前key对应位置
        BSTNode<K, V> parent = null;
        while (node != null) {
            if (key.compareTo(node.key) < 0) {
                parent = node;
                //当前key小于节点key，向左走
                node = node.left;
            } else if (key.compareTo(node.key) > 0) {
                //当前key大于节点key，向右走
                node = node.right;
            } else {
                //找到key对应的节点
                break;
            }
        }
        //返回后任值
        if(node == null){
            //没找到key对应节点返回null
            return null;
        }else{
            //找到
            if(node.right == null){
                //当前节点没有右子树，则找自左而来最近的祖先
                return parent == null ? null :parent.value;
            }else{
                //当前节点有右子树，则从右子树中找最小值
                return doMin(node.right);
            }
        }
    }

    /**
     * 根据关键字删除
     *
     * @param key 关键字
     * @return 被删除关键字对应值
     */
    public V delete(K key) {
        return null;
    }

    /**
     * 找到 <key 的所有值
     *
     * @param key 关键字
     * @return <key 的所有值
     */
    public List<V> less(K key) {
        return null;
    }

    /**
     * 找到 >key 的所有值
     *
     * @param key 关键字
     * @return >key 的所有值
     */
    public List<V> greater(K key) {
        return null;
    }

    /**
     * 找到 >minKey 且 <maxKey 的所有值
     *
     * @param minKey 最小范围关键字
     * @param maxKey 最大范围关键字
     * @return >minKey 且 <maxKey 的所有值
     */
    public List<V> between(K minKey, K maxKey) {
        return null;
    }
}
