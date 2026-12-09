package p06_matrix;

/**
 * 搜索二维矩阵 II
 */
public class Solution240 {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int up = 0, right = n - 1;
        while (up < m && right >= 0) {
            if (matrix[up][right] == target) return true;
            else if (matrix[up][right] > target) right--;
            else if (matrix[up][right] < target) up++;
        }
        return false;
    }
}

/*
右上角排除法
 */
