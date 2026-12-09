package p13_heap;

import java.util.*;

/**
 * 前 K 个高频元素
 */
public class Solution347_ {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int x : nums) {
            map.merge(x, 1, Integer::sum);
        }

        int max = Collections.max(map.values());
        List<Integer>[] list = new ArrayList[nums.length + 1];
        Arrays.setAll(list, _ -> new ArrayList<>());

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            list[entry.getValue()].add(entry.getKey());
        }

        int[] ans = new int[k];
        int j = 0;
        for (int i = max; j < k; i--) {
            for (int x : list[i]) {
                ans[j++] = x;
            }
        }
        return ans;
    }
}
