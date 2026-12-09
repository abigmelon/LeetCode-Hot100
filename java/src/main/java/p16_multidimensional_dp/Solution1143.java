package p16_multidimensional_dp;

import java.util.Arrays;

/**
 * 最长公共子序列
 */
public class Solution1143 {
    public int longestCommonSubsequence(String text1, String text2) {
        char[] str1 = text1.toCharArray();
        char[] str2 = text2.toCharArray();

        int m = str1.length;
        int n = str2.length;

        int[][] memo = new int[m][n];

        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        return dfs(m - 1, n - 1, memo, str1, str2);
    }

    private int dfs(int i, int j, int[][] memo, char[] str1, char[] str2) {
        if (i < 0 || j < 0) {
            return 0;
        }
        if (memo[i][j] != -1) {
            return memo[i][j];
        }
        if (str1[i] == str2[j]) {
            return memo[i][j] = dfs(i - 1, j - 1, memo, str1, str2) + 1;
        }
        return memo[i][j] = Math.max(dfs(i - 1, j, memo, str1, str2),
                dfs(i, j - 1, memo, str1, str2));
    }
}
