package com.yq.search;

/**
 * 二分查找法平衡版
 */
public class BinarySearchBalance {
    public static int binarySearch(int[] a, int target){
        int i=0, j = a.length;
        while(1 < j - i) {
            //(i+j)/2
            int m = i + j >>> 1;
            if (target < a[m]) {
                //目标在左边
                j = m;
            }else {
                i = m;
            }
        }
        if(a[i] == target){
            return i;
        }
        return -1;
    }
}
