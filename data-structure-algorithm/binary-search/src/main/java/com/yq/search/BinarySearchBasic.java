package com.yq.search;

/**
 * 二分查找（基础版）
 */
public class BinarySearchBasic {
    public static int binarySearch(int[] a, int target) {
        int i = 0, j = a.length-1;
        while (i <= j) {
            //(i+j)/2
            int m = i + j >>> 1;
            if (target < a[m]) {
                //目标在左边
                j = m - 1;
            } else if (a[m] < target) {
                //目标在右边
                i = m + 1;
            } else {
                //找到目标
                return m;
            }
        }
        //没有找到target直接返回-1
        return -1;
    }
}
