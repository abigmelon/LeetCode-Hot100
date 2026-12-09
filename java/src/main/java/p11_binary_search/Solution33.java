package p11_binary_search;

/**
 * 搜索旋转排序数组
 */
public class Solution33 {
    public int search(int[] nums, int target) {
        int tail = nums[nums.length - 1];
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] >= nums[left]) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else left = mid + 1;
            } else {
                if (target > nums[mid] && target <= tail) {
                    left = mid + 1;
                } else right = mid - 1;
            }
        }
        return -1;
    }
}

/*
画图理解。
 */
