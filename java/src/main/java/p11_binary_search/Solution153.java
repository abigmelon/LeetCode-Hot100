package p11_binary_search;

/**
 * 寻找旋转排序数组中的最小值
 */
public class Solution153 {
    public int findMin(int[] nums) {
        int head = nums[0];
        int tail = nums[nums.length - 1];
        if (head <= tail) return head;

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= tail) right = mid;
            else left = mid + 1;
        }

        return nums[right];
    }
}
