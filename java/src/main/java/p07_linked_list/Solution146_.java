package p07_linked_list;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * LRU 缓存
 */
public class Solution146_ {
    class LRUCache {
        private static class Node {
            int key;
            int value;
            Node prev;
            Node next;

            Node(int key, int value) {
                this.key = key;
                this.value = value;
            }
        }

        Map<Integer, Node> map = new HashMap<>();
        private int capacity;
        Node head = new Node(0, 0);
        Node tail = new Node(0, 0);

        public LRUCache(int capacity) {
            this.capacity = capacity;
            head.next = tail;
            tail.prev = head;
        }

        private void remove(Node node) {
            node.next.prev = node.prev;
            node.prev.next = node.next;
        }

        private void addFirst(Node node) {
            node.next = head.next;
            head.next = node;

            node.prev = head;
            node.next.prev = node;
        }

        public int get(int key) {
            Node node = map.get(key);
            if (node == null)
                return -1;

            remove(node);
            addFirst(node);

            return node.value;
        }

        public void put(int key, int value) {
            Node node = map.get(key);

            if (node != null) {
                node.value = value;
                remove(node);
                addFirst(node);
                return;
            }

            node = new Node(key, value);
            map.put(key, node);
            addFirst(node);

            if (map.size() > capacity) {
                Node removed = tail.prev;
                remove(removed);
                map.remove(removed.key);
            }

            return;
        }
    }

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
}

/*
回头记得再看一眼
 */
