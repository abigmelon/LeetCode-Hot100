package p07_linked_list;

import java.util.PriorityQueue;

/**
 * 合并 K 个升序链表
 */
public class Solution23_ {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);

        for (ListNode head : lists) {
            if (head != null) pq.offer(head);
        }

        ListNode dummy = new ListNode();
        ListNode curr = dummy;

        while (!pq.isEmpty()) {
            ListNode head = pq.poll();
            if (head.next != null) pq.offer(head.next);
            curr.next = head;
            curr = curr.next;
        }

        return dummy.next;
    }

    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}

/*
用一个堆维护当前的最小值
思路其实不难，但是我忘记怎么使用堆了。回头记得复习一下
 */

