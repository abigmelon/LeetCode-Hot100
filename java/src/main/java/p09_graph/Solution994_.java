package p09_graph;

import java.util.ArrayList;
import java.util.List;

/**
 * 腐烂的橘子
 */
public class Solution994_ {
    private int[][] dirs = {{-1, 0}, {0, 1}, {0, -1}, {1, 0}};

    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int fresh_cnt = 0;

        List<int[]> list = new ArrayList<>();
        int time = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) fresh_cnt++;
                else if (grid[i][j] == 2) {
                    list.add(new int[]{i, j});
                }
            }
        }

        while (fresh_cnt > 0 && !list.isEmpty()) {
            time++;
            List<int[]> tmp = list;
            list = new ArrayList<>();
            for (int[] pos : tmp) {
                for (int[] d : dirs) {
                    int i = pos[0] + d[0];
                    int j = pos[1] + d[1];
                    if (i >= 0 && i < m && j >= 0 && j < n && grid[i][j] == 1) {
                        fresh_cnt--;
                        list.add(new int[]{i, j});
                        grid[i][j] = 2;
                    }
                }
            }
        }

        return fresh_cnt > 0 ? -1 : time;
    }
}
