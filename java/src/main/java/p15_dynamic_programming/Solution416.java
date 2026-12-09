package p15_dynamic_programming;

import java.util.Arrays;

/**
 * 分割等和子集
 */
public class Solution416 {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        if (n < 2) return false;
        int ans = 0;
        for (int num : nums) {
            ans += num;
        }
        if (ans % 2 == 1) return false;

        int target = ans / 2;
        int[][] memo = new int[n][target + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        return dfs(n - 1, target, nums, memo);
    }

    private boolean dfs(int i, int target, int[] nums, int[][] memo) {
        if (target == 0) return true;
        if (i < 0) return false; // 无数可用了
        if (memo[i][target] != -1) {
            return memo[i][target] == 1;
        }
        boolean ans = false;
        if (target < nums[i]) {
            ans = dfs(i - 1, target, nums, memo);
        } else {
            ans = dfs(i - 1, target - nums[i], nums, memo) ||
                    dfs(i - 1, target, nums, memo);
        }
        memo[i][target] = ans ? 1 : 0;
        return ans;
    }
}
