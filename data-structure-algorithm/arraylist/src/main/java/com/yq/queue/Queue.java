package com.yq.queue;

public interface Queue<E> {
    /**
     * 将指定的元素插入到队列
     *
     * @param value 加入队列的值
     * @return 返回true则添加成功 返回false则添加失败
     */
    boolean offer(E value);

    /**
     * 获取并移除这个队列的头部的值;
     *
     * @return 获取成功返回节点的值，获取失败返回null
     */
    E poll();

    /**
     * 获取队列头部的值但不移除
     *
     * @return
     */
    E peek();

    /**
     * 判断队列是否为空
     *
     * @return
     */
    boolean isEmpty();

    /**
     * 判断队列是否满
     *
     * @return 满返回true，没满返回false
     */
    boolean isFull();
}
