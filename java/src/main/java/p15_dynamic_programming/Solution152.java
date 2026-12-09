package p15_dynamic_programming;

/**
 * 乘积最大子数组
 */
public class Solution152 {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int[] max = new int[n];
        int[] min = new int[n];
        max[0] = nums[0];
        min[0] = nums[0];

        for (int i = 1; i < n; i++) {
            int x = nums[i];
            max[i] = Math.max(Math.max(max[i - 1] * x, min[i - 1] * x), x);
            min[i] = Math.min(Math.min(min[i - 1] * x, max[i - 1] * x), x);
        }

        int ans = nums[0];

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, max[i]);
        }

        return ans;
    }
}

/*
由于数组中负数的存在，最大的可能变成最小，最小的可能变成最大
所以就需要对三个数进行比较，然后维护两个数组。
 */
