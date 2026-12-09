package p01_hash;

import java.util.HashSet;
import java.util.Set;

/**
 * 最长连续序列
 */
public class Solution128 {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int ans = 0;

        for (int num : set) {
            if (set.contains(num - 1)) continue;
            int num_plus = num + 1;
            while (set.contains(num_plus)) num_plus++;
            ans = Math.max(ans, num_plus - num);
        }

        return ans;
    }
}

