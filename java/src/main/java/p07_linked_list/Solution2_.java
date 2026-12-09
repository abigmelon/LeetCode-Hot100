package p07_linked_list;

/**
 * 两数相加
 */
public class Solution2_ {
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

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        return adder(l1, l2, 0);
    }

    public ListNode adder(ListNode l1, ListNode l2, int carry) {
        if (l1 == null && l2 == null && carry == 0) {
            return null;
        }

        int sum = carry;
        if (l1 != null) {
            sum += l1.val;
            l1 = l1.next;
        }
        if (l2 != null) {
            sum += l2.val;
            l2 = l2.next;
        }

        return new ListNode(sum % 10, adder(l1, l2, sum / 10));
    }
}

/*
顺着链表从头往后逐位相加，进位往后传
注意结束条件必须是l1，l2都为空并且carry也为0才返回null，不然进位会丢
两条链表长度不一样时，短的先变成null，长的继续走，短的那边当0处理
 */


