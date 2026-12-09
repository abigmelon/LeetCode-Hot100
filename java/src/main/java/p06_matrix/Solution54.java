package p06_matrix;

import java.util.ArrayList;
import java.util.List;

/**
 * 螺旋矩阵
 */
public class Solution54 {
    public List<Integer> spiralOrder(int[][] matrix) {
        int up = 0, right = matrix[0].length - 1, down = matrix.length - 1, left = 0;
        List<Integer> ans = new ArrayList<>();

        while (true) {
            for (int j = left; j <= right; j++) ans.add(matrix[up][j]);
            if (++up > down) break;

            for (int i = up; i <= down; i++) ans.add(matrix[i][right]);
            if (--right < left) break;

            for (int j = right; j >= left; j--) ans.add(matrix[down][j]);
            if (--down < up) break;

            for (int i = down; i >= up; i--) ans.add(matrix[i][left]);
            if (++left > right) break;
        }
        return ans;
    }
}

/*
维护四个边界
 */

