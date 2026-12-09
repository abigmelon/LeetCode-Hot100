package p07_linked_list;

/**
 * 两两交换链表中的节点
 */
public class Solution24_ {
    public class ListNode {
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

    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode prev = head;
        ListNode curr = head.next;
        ListNode temp = head.next.next;

        curr.next = prev;
        prev.next = swapPairs(temp);

        return curr;
    }
}

/*
注意最后两行的逻辑
 */
