package p10_backtracking;

/**
 * 单词搜索
 */
public class Solution79 {
    public boolean exist(char[][] board, String word) {
        char[] w = word.toCharArray();
        // 对于每一个矩阵中的字母，只要满足这个字母是字符串的第 0 位，就开始 dfs
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == w[0] && dfs(i, j, 0, board, w)) return true;
            }
        }
        return false;
    }

    private final int[][] dirs = {{0, -1}, {0, 1}, {1, 0}, {-1, 0}};

    /**
     * @param index 匹配进度
     */
    private boolean dfs(int i, int j, int index, char[][] board, char[] w) {
        // 匹配错误，直接 return
        if (board[i][j] != w[index]) {
            return false;
        }

        // 匹配正确并且位数足够，直接 return true
        if (index == w.length - 1) {
            return true;
        }
        board[i][j] = '0'; // 标记这一位正在被访问

        // 遍历 4 个方向
        for (int[] dir : dirs) {
            int x = i + dir[0];
            int y = j + dir[1];

            if (x >= 0 && x < board.length
                    && y >= 0 && y < board[0].length
                    && dfs(x, y, index + 1, board, w)) {
                return true;
            }
        }

        board[i][j] = w[index]; // 没有 return true 跳出循环了，说明这 1 位没有用，还原
        return false;
    }
}
