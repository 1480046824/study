package com.yq.array;

import org.junit.Test;

/**
 * @author :
 * @description :
 * @createTime : 2023/10/9 22:00
 * @updateUser :
 * @updateTime :
 * @updateRemark :
 */

public class Solution {
    public class ListNode {
        int val;
        ListNode next = null;

        public ListNode(int val) {
            this.val = val;
        }
    }


    /**
     * 代码中的类名、方法名、参数名已经指定，请勿修改，直接返回方法规定的值即可
     *
     * @param head ListNode类
     * @param k    int整型
     * @return ListNode类
     */

    public ListNode rotateLinkedList(ListNode head, int k) {
        // write code here

        int i = 0; //索引
        for (ListNode p = head; p.next != null; p = p.next, i++) {

        }
        int j = 0;
        ListNode result = null;
        for (ListNode p = head; p.next != null; p = p.next, j++) {
            if (j == i - k) {
                result = p.next;
                p.next = null;
            }
        }
        int z = 0;
        for (ListNode p = result; p != null; p = p.next, z++) {
            if (p.next == null) {
                p.next = head;
                break;
            }
        }
        return result;
    }
    @Test
    public void  test(){
        ListNode head = new ListNode(5);
        head.next = new ListNode(4);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(2);
        head.next = new ListNode(1);
        rotateLinkedList(head,3);
    }

}
