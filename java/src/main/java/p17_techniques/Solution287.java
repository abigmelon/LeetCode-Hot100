package p17_techniques;

/**
 * 寻找重复数
 */
public class Solution287 {
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;
        while (true) {
            slow = nums[slow];
            fast = nums[nums[fast]];
            if (slow == fast) break;
        }

        int head = 0;
        while (slow != head) {
            slow = nums[slow];
            head = nums[head];
        }

        return slow;
    }
}
