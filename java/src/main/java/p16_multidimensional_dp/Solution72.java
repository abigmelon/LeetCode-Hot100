package p16_multidimensional_dp;

/**
 * 编辑距离
 */
public class Solution72 {
    public int minDistance(String word1, String word2) {
        char[] str1 = word1.toCharArray();
        char[] str2 = word2.toCharArray();

        int m = str1.length;
        int n = str2.length;

        int[][] memo = new int[m + 1][n + 1];
        memo[0][0] = 0;

        for (int i = 1; i <= m; i++) {
            memo[i][0] = i;
        }

        for (int j = 1; j <= n; j++) {
            memo[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (str1[i - 1] == str2[j - 1]) {
                    memo[i][j] = memo[i - 1][j - 1];
                } else {
                    memo[i][j] = Math.min(Math.min(memo[i - 1][j - 1], memo[i - 1][j]),
                            memo[i][j - 1]) + 1;
                }
            }
        }

        return memo[m][n];
    }
}
