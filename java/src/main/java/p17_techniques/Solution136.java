package p17_techniques;

/**
 * 只出现一次的数字
 */
public class Solution136 {
    public int singleNumber(int[] nums) {
        int ans = nums[0];
        if (nums.length == 1) return nums[0];
        for (int i = 1; i < nums.length; i++) {
            ans ^= nums[i];
        }
        return ans;
    }
}
