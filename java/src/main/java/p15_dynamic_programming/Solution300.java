package p15_dynamic_programming;

/**
 * 最长递增子序列
 */
public class Solution300 {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] memo = new int[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, dfs(i, nums, memo));
        }
        return ans;
    }

    private int dfs(int i, int[] nums, int[] memo) {
        if (memo[i] != 0) {
            return memo[i];
        }
        int res = 0;
        for (int j = 0; j < i; j++) {
            if (nums[j] < nums[i]) {
                res = Math.max(res, dfs(j, nums, memo));
            }
        }

        res++;
        memo[i] = res;
        return memo[i];
    }
}

/*
同样尝试使用记忆数组的方式做
 */
