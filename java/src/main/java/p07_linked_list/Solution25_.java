package p07_linked_list;

/**
 * K 个一组翻转链表
 */
public class Solution25_ {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || head.next == null) return head;
        ListNode nextHead = head;

        for (int i = 0; i < k; i++) {
            if (nextHead == null) return head;
            //注意这里的检查时机，一定是先检查再遍历
            nextHead = nextHead.next;
        }

        ListNode prev = null;
        ListNode curr = head;

        while (curr != nextHead) {
            ListNode tmp = curr.next;
            curr.next = prev;

            prev = curr;
            curr = tmp;
        }

        head.next = reverseKGroup(nextHead, k);

        return prev;
    }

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
}

/*
这道题比较接近反转链表，难点在怎么处理这一组和下一组开头的连接。
画画图理解一下，之前一个理解上的错误是误以为一开始为null的prev的next是curr，但实际上并没有这层关系。
 */
