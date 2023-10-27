package com.yq.search;

/**
 * 二分查找（leftmost）: 当有重复元素返回最左边索引
 *  Returns: 返回 >= target的最靠左索引
 */
public class BinarySearchLeftmost {
    public static int binarySearch(int[] a, int target) {
        int i = 0, j = a.length-1;
        //预备值
        while (i <= j) {
            //(i+j)/2
            int m = i + j >>> 1;

            if (target <= a[m]) {
                //目标在左边
                j = m - 1;
            } else {
                //目标在右边
                i = m + 1;
            }
        }
        return i;
    }
}
