package com.yq.search;

/**
 * 二分查找（rightmost）: 当有重复元素返回最右边索引
 * Returns: 返回 <= target的最靠右索引
 */
public class BinarySearchRightmost {
    public static int binarySearch(int[] a, int target) {
        int i = 0, j = a.length-1;
        while (i <= j) {
            //(i+j)/2
            int m = i + j >>> 1;

            if (target < a[m]) {
                j = m - 1;
            } else {
                i = m + 1;
            }
        }
        return i-1;
    }
}
