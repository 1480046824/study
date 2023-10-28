package com.yq.heap;

import java.util.ArrayList;
import java.util.function.Consumer;

/**
 * @description 小顶堆
 */
public class MinHeap {
    private int[] array; //数组
    private int capacity; //容量
    private int size; //当前元素个数

    private static final int DEFAULT_CAPACITY = 10; //默认容量

    public MinHeap() {
    }

    public MinHeap(int capacity) {
        this.capacity = capacity;
    }

    public MinHeap(int[] array) {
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
     * 建堆:找到最后的非叶子节点；从后向前，对每个节点执行下潜
     */
    private void heapify() {
        //如何找到最后的非叶子节点 size/2 - 1
        for (int i = size / 2 - 1; i >= 0; i--) {
            //对当前节点执行下潜
            down(i);
        }
    }

    /**
     * 下潜：直到下潜节点小于所有的子节点或下潜为非叶子节点
     *
     * @param parent 要下潜节点的索引
     */
    private void down(int parent) {
        int left = 2 * parent + 1;
        int right = 2 * parent + 2;
        int min = parent;
        if (left < size && array[min] > array[left]) {
            min = left;
        }
        if (right < size && array[min] > array[right]) {
            min = right;
        }
        if (min != parent) {
            //找到了更大的孩子并交换位置
            swap(min, parent);
            down(min);
        }
    }

    /**
     * 上浮: 直到 e 大于父元素或到堆顶
     *
     * @param e 新加入元素
     */
    private void up(int e) {
        int child = size;
        while (child > 0) {
            int parent = (child - 1) / 2;
            if (e < array[parent]) {
                //当前元素小于父节点继续上浮
                array[child] = array[parent];
            } else {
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
            consumer.accept(i);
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

    /**
     * 求数组第k大元素
     * <p>
     * 算法描述：
     * - 向小顶堆放入前k个元素
     * - 剩余元素
     * · 若 <= 堆顶元素，则略过
     * · 若 >= 堆顶元素，则替换为堆顶元素
     * - 这样小顶堆始终保留的是到目前为止，前k大的元素
     * - 循环结束，堆顶元素即为第k大元素
     * </p>
     *
     * @param numbers 数组
     * @param k 需要求取的第k次序
     * @return 返回第k大元素
     */
    public int findKthLargest(int[] numbers, int k) {
        MinHeap minHeap = new MinHeap(k);
        for (int i = 0; i < k; i++) {
            minHeap.offer(numbers[i]);
        }
        for (int i = k ; i < numbers.length; i++) {
            if (minHeap.peek() < numbers[i]) {
                minHeap.replace(numbers[i]);
            }
        }
        return minHeap.peek();
    }

    public static void main(String[] args) {
        /**
         *  求数组第k大元素
         */
        int[] a =  {1,10,8,9,26,7,2,9,26,78,5,87,9,27,59};
        System.out.println(new MinHeap().findKthLargest(a, 14));
    }
}
