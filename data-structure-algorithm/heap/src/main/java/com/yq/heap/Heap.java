package com.yq.heap;

import java.util.Arrays;
import java.util.function.Consumer;

/**
 * @description 堆:当max为true则为大顶堆，当max为fasle则为小顶堆
 */
public class Heap {
    private int[] array; //数组
    private int capacity; //容量
    private int size; //当前元素个数
    private boolean max; //用来指定是大顶堆还是小顶堆

    private static final int DEFAULT_CAPACITY = 10; //默认容量

    public Heap() {
    }

    public Heap(int capacity,boolean max) {
        this.capacity = capacity;
        this.max = max;
    }

    public Heap(int[] array) {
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
     * 下潜
     *
     * @param parent 要下潜节点的索引
     */
    private void down(int parent) {
        int left = 2 * parent + 1;
        int right = 2 * parent + 2;
        int maxOrMin = parent;
        if (left < size && (max ? array[maxOrMin] < array[left] :  array[maxOrMin] > array[left])) {
            maxOrMin = left;
        }
        if (right < size && (max ? array[maxOrMin] < array[right] : array[maxOrMin] > array[right])) {
            maxOrMin = right;
        }
        if (maxOrMin != parent) {
            //找到了更大的孩子并交换位置
            swap(maxOrMin, parent);
            down(maxOrMin);
        }

    }

    /**
     * 上浮
     *
     * @param e 新加入元素
     */
    private void up(int e) {
        int child = size;
        while (child > 0) {
            int parent = (child - 1) / 2;
            boolean cmp = max ? e > array[parent] : e < array[parent];
            if (cmp) {
                //当前元素大于父节点继续上浮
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
        E04Leetcode295 head = new E04Leetcode295();

        head.addNum(15);
        head.addNum(51);
        head.addNum(14);
        head.addNum(1);
       /* head.loop();*/
        System.out.println(head.findMedian());
    }
    /**
     * 求数据流中位数
     *
     * <p>
     *     算法描述：
     *          - 创建2个堆，左边大顶堆，右边小顶堆
     *          - 为保证两边数据的平衡
     *              ·两边个数一样时，左边个数加一
     *              ·两边个数不一样时，右边个数加一
     *          - 但是，随便一个数能直接加入吗？
     *              · 左边个数加一时，把新元素加在右边，弹出右边最小的加在左边
     *              · 右边个数加一时，把新元素加在左边，弹出左边最大的加在右边
     *          - 两边数据一样，左右各取堆顶元素求平均；左边多一个，则取左边堆顶元素
     * </p>
     */
    private static class E04Leetcode295{
        Heap leftHeap = new Heap(10, true);
        Heap rightHeap = new Heap(10, false);

        void loop(){
            System.out.println("大顶堆：");
            leftHeap.loop(new Consumer<Integer>() {
                @Override
                public void accept(Integer integer) {
                    System.out.print(integer);
                }
            });
            System.out.println("小顶堆：");
            rightHeap.loop(new Consumer<Integer>() {
                @Override
                public void accept(Integer integer) {
                    System.out.print(integer);
                }
            });
        }
        //添加数据
        void addNum(int element){
            if(leftHeap.size() == rightHeap.size()){
                rightHeap.offer(element);
                leftHeap.offer(rightHeap.poll());
            }else {
                leftHeap.offer(element);
                rightHeap.offer(leftHeap.poll());
            }
        }

        double findMedian(){
            if(leftHeap.size() == rightHeap.size()){
                return (leftHeap.peek() + rightHeap.peek()) / 2.0;
            }else {
                return leftHeap.peek();
            }
        }
    }
}
