package p05_array;

/**
 * 最大子数组和
 */
public class Solution53 {
    public int maxSubArray(int[] nums) {
        int size = nums.length;
        if (size == 0) return 0;
        int[] dp = new int[size];
        dp[0] = nums[0];
        int max = nums[0];
        for (int i = 1; i < size; i++) {
            if (dp[i - 1] <= 0) dp[i] = nums[i];
            else dp[i] = dp[i - 1] + nums[i];
            max = Math.max(dp[i], max);
        }
        return max;
    }
}

/*
动态规划
 */

