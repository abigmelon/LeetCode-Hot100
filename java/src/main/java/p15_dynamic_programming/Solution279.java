package p15_dynamic_programming;

import java.util.Arrays;

/**
 * 完全平方数
 */
public class Solution279 {
    private final static int MAX = 10001;
    private final static int[][] func = new int[101][MAX];

    static {
        Arrays.fill(func[0], Integer.MAX_VALUE / 2);
        func[0][0] = 0;
        for (int i = 1; i * i < MAX; i++) {
            for (int j = 1; j < MAX; j++) {
                if (j < i * i) {
                    func[i][j] = func[i - 1][j];
                } else {
                    func[i][j] = Math.min(func[i - 1][j], func[i][j - i * i] + 1);
                }
            }
        }
    }

    public int numSquares(int n) {
        return func[(int) Math.sqrt(n)][n];
    }
}
