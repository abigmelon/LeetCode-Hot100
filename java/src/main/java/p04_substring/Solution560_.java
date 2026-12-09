package p04_substring;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * 和为 K 的子数组
 */
public class Solution560_ {
    public int subarraySum(int[] nums, int k) {
        int length = nums.length;
        int[] pre = new int[length + 1];
        for (int i = 0; i < length; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }
        Map<Integer, Integer> map = new HashMap<>();
        int ans = 0;

        for (int c : pre) {
            ans += map.getOrDefault(c - k, 0); //注意这里存的key是c - k，因为求子数组是把前缀和相减
            map.merge(c, 1, Integer::sum);
        }

        return ans;
    }
}

// 用map是因为一个前缀和可能不止出现一次

