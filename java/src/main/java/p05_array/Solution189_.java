package p05_array;

/**
 * 轮转数组
 */
public class Solution189_ {
    public void rotate(int[] nums, int k) {
        int ops = k % nums.length;
        if (ops == 0) return;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, ops - 1);
        reverse(nums, ops, nums.length - 1);
    }

    public void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int tmp = nums[start];
            nums[start] = nums[end];
            nums[end] = tmp;
            start++;
            end--;
        }
    }
}

/*
翻转数组
 */

