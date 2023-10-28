package com.yq.heap;

import java.util.ArrayList;
import java.util.function.Consumer;

/**
 * <p>
 * 1. 若array[0，...，n-1]表示一颗完全二叉树的顺序存储模式，则双亲节点指针和孩子结点指针之间的内在关系如下：
 * <p>
 * 　　任意一节点指针 i：父节点：i==0 ? null : (i-1)/2
 * <p>
 * 　　　　　　　　　　  左孩子：2*i + 1
 * <p>
 * 　　　　　　　　　　  右孩子：2*i + 2
 * <p>
 * 2. 堆的定义：n个关键字序列array[0，...，n-1]，当且仅当满足下列要求：(0 <= i <= (n-1)/2)
 * <p>
 * 　　　　　　① array[i] <= array[2*i + 1] 且 array[i] <= array[2*i + 2]； 称为小根堆；
 * ② array[i] >= array[2*i + 1] 且 array[i] >= array[2*i + 2]； 称为大根堆；
 * 3. 如何找到最后的非叶子节点 size/2 - 1
 * </p>
 *
 * @description 大顶堆
 */
public class MaxHeap {
    private int[] array; //数组
    private int capacity; //容量
    private int size; //当前元素个数

    private static final int DEFAULT_CAPACITY = 10; //默认容量

    public MaxHeap() {
    }

    public MaxHeap(int capacity) {
        this.capacity = capacity;
    }

    public MaxHeap(int[] array) {
        this.array = array;
        this.size = array.length;
        this.heapify();
    }

    /**
     * 扩容
     *
     * @param size 当前元素个数
     */
    private void ensureCapacityInternal(int size) {
        if (array == null || array.length == 0) {
            //初始化数组
            capacity = Math.max(DEFAULT_CAPACITY, capacity);
            array = new int[capacity];
        }
        if (size >= capacity) {
            //扩容
            capacity += (capacity >> 1);
            int[] newArray = new int[capacity];
            System.arraycopy(array, 0, newArray, 0, array.length);
        }
    }

    /**
     * 建堆:
     */
    private void heapify() {
        //如何找到最后的非叶子节点 size/2 - 1
        for (int i = size / 2 - 1; i >= 0; i--) {
            //对当前节点执行下潜
            down(i);
        }
    }

    /**
     * 下潜：直到下潜节点大于所有的子节点或下潜为非叶子节点
     *
     * @param parent 要下潜节点的索引
     */
    private void down(int parent) {
        int left = 2 * parent + 1;
        int right = 2 * parent + 2;
        int max = parent;
        if (left < size && array[max] < array[left]) {
            max = left;
        }
        if (right < size && array[max] < array[right]) {
            max = right;
        }
        if (max != parent) {
            //找到了更大的孩子并交换位置
            swap(max, parent);
            down(max);
        }

    }

    /**
     * 上浮: 直到 e 小于父元素或到堆顶
     *
     * @param e 新加入元素
     */
    private void up(int e) {
        int child = size;
        while (child > 0) {
            int parent = (child - 1) / 2;
            if (e > array[parent]) {
                //当前元素大于父节点继续上浮
                array[child] = array[parent];
            } else {
                //找到了当前元素对应的位置并赋值
                break;
            }
            child = parent;
        }
        array[child] = e;
    }

    /**
     * 交换两个索引处的位置
     *
     * @param i 第一个元素索引
     * @param j 第二个元素索引
     */
    private void swap(int i, int j) {
        int value = array[i];
        array[i] = array[j];
        array[j] = value;

    }

    /**
     * 向数组尾部添加元素
     *
     * @param e 新加入元素
     * @return 返回true则添加成功，返回false添加失败
     */
    public boolean offer(int e) {
        //扩容
        ensureCapacityInternal(size);
        if(size == 0){
            array[size++] = e;
            return true;
        }
        up(e);
        size++;
        return true;
    }

    /**
     * 删除堆顶元素：将数组头部元素和数组尾部元素交换位置并移除尾部元素，将数组头部元素下潜
     *
     * @return 返回被删除元素
     */
    public int poll() {
        swap(0, size - 1);
        int result = array[--size];
        down(0);
        return result;
    }

    /**
     * 按照索引删除元素
     *
     * @param index 待删除元素的索引
     */
    public int poll(int index) {
        swap(index, size - 1);
        int result = array[--size];
        down(index);
        return result;
    }

    /**
     * 替换堆顶元素
     *
     * @param replaced 被添加的新元素
     */
    public void replace(int replaced) {
        array[0] = replaced;
        down(0);
    }

    /**
     * 获取堆顶元素
     *
     * @return 堆顶元素
     */
    public int peek() {
        return array[0];
    }

    /**
     * 遍历
     *
     * @param consumer
     */
    public void loop(Consumer<Integer> consumer) {
        for (int i = 0; i < size; i++) {
            consumer.accept(array[i]);
        }
    }
    /**
     * Returns the number of elements in this list.
     *
     * @return the number of elements in this list
     */
    public int size() {
        return size;
    }
    public static void main(String[] args) {
        /**
         * 堆排序
         * <p>
         * 算法描述：
         *   - 建立大顶堆
         *   - 将堆顶元素与堆底元素交换，缩小并下潜调整堆
         *   - 重复2直到堆只有一个元素
         * </p>
         */
        int[] a =  {1,10,8,9,26,7,2,9,26,78,5,87,9,27,59};
        MaxHeap maxHeap = new MaxHeap(a);
        maxHeap.heapify(); //建立大顶堆
        ArrayList<Integer> result = new ArrayList<>();
        while(maxHeap.size > 1) {
            maxHeap.swap(0, maxHeap.size-1 );
            result.add(maxHeap.poll(maxHeap.size - 1));
            maxHeap.down(0);
        }
        for (Integer integer : result) {
            System.out.print(integer + " ");
        }




    }


}
