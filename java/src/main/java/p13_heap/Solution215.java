package p13_heap;

import java.util.PriorityQueue;

/**
 * 数组中的第 K 个最大元素
 */
public class Solution215 {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);

        for (int n : nums) {
            pq.offer(n);
        }

        for (int i = 0; i < k - 1; i++) {
            pq.poll();
        }

        return pq.peek();
    }
}
