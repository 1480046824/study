package com.yq.recursion;

public class Recursion {
    /**
     * 通过递归实现 阶乘
     * n! = n*(n-1)*(n-2)·····3*2*1
     */
    public static int factorial(int n) {
        if(n == 1){
            return 1;
        }
        return n*factorial(n-1);
    }
    /**
     * 通过递归实现 字符串反序输出
     */
    public  void stringAntithesis(String str){
        antithesis(0,str);
    }
    private void antithesis(int n,String str){
        if(n > str.length() - 1){
            return ;
        }
        antithesis(n+1,str);
        System.out.println(str.charAt(n));
    }
    /**
     * 通过递归实现 冒泡算法排序
     */
    public static void bubble(int index,int[] array){
        for(int i = 0;i < index;i++){
            if(array[i]>array[i+1]){
                //交换位置
                int a = array[i];
                array[i] = array[i+1];
                array[i+1] = a;
            }
        }
        if(index == 1){
            return ;
        }
        bubble(index-1,array);
    }
    /**
     * 通过递归实现 冒泡算法排序（改进版）
     */
    public static void bubble1(int index,int[] array){
        if(index == 0){
            return ;
        }
        int x = 0;
        for(int i = 0;i < index;i++){
            if(array[i]>array[i+1]){
                //交换位置
                int a = array[i];
                array[i] = array[i+1];
                array[i+1] = a;
                x = i;
            }
        }
        bubble(x,array);
    }
    /**
     * 通过递归实现 插入排序
     */
    public static void insertSort(int[] array,int position){
        int t = position;
        int a = array[position];
        //找出要插入的位置
        while(t >= 1 && a < array[t - 1]){
            array[t] = array[t - 1];
            t--;
        }
        //插入
        array[t] = a;

        if(position < array.length - 1){
            insertSort(array,position + 1);
        }
    }
    /**
     * 通过递归实现 二分查找
     */
    public static int binarySearch(){
        return 0;
    }
    /**
     * 通过递归计算 斐波那契
     * 兔子问题、青蛙跳台阶、计算递归时间复杂度
     */
    public static int fibonacci(){
        return 0;
    }
}
