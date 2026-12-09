package p11_binary_search;

/**
 * 在排序数组中查找元素的第一个和最后一个位置
 */
public class Solution34 {
    public int[] searchRange(int[] nums, int target) {
        int start = binary1(nums, target);
        if (start == nums.length || target != nums[start]) {
            return new int[]{-1, -1};
        }
        int end = binary1(nums, target + 1) - 1;
        return new int[]{start, end};
    }

    private int binary1(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}
