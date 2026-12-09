package p17_techniques;

/**
 * 下一个排列
 */
public class Solution31 {
    public void nextPermutation(int[] nums) {
        int n = nums.length;

        int i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;

        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i] && j > 0) j--;
            int temp = nums[j];
            nums[j] = nums[i];
            nums[i] = temp;
        }

        swap(nums, i + 1, n - 1);
    }

    private void swap(int[] nums, int left, int right) {
        while (left < right) {
            int tmp = nums[left];
            nums[left] = nums[right];
            nums[right] = tmp;
            left++;
            right--;
        }
    }
}
