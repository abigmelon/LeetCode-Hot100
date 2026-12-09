package p14_greedy;

/**
 * 跳跃游戏
 */
public class Solution55 {
    public boolean canJump(int[] nums) {
        int right = 0;
        for (int i = 0; i < nums.length; i++) {
            if (right < i) return false;
            right = Math.max(right, i + nums[i]);
        }
        return true;
    }
}
