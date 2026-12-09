package p07_linked_list;

/**
 * 随机链表的复制
 */
public class Solution138_ {
    class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    public Node copyRandomList(Node head) {
        for (Node curr = head; curr != null; curr = curr.next.next) {
            Node temp = new Node(curr.val);
            temp.next = curr.next;
            curr.next = temp;
        }

        for (Node curr = head; curr != null; curr = curr.next.next) {
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }
        }

        Node dummy = new Node(0);
        Node tail = dummy;
        for (Node curr = head; curr != null; curr = curr.next, tail = tail.next) {
            Node newNode = curr.next;
            tail.next = newNode;
            curr.next = newNode.next;
        }

        return dummy.next;
    }
}

/*
1 -> 1' -> 2 -> 2' -> 3 -> 3' ->...
先用next关系复制一份链表，变成这样交错的形式，再去复制隐含的random关系
最后把复制完的'链表抠出来
 */

