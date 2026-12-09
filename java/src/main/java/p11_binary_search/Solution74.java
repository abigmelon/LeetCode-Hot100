package p11_binary_search;

/**
 * 搜索二维矩阵
 */
public class Solution74 {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int top = 0, bottom = m - 1;
        while (top <= bottom) {
            int mid = (top + bottom) >> 1;
            if (matrix[mid][n - 1] < target) {
                top = mid + 1;
            } else {
                bottom = mid - 1;
            }
        }
        if (top == m) return false;
        return searchInsert2(matrix[top], target);
    }

    public boolean searchInsert2(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = (left + right) >> 1;
            if (nums[mid] == target) {
                return true;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}
