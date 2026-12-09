package p09_graph;

import java.util.ArrayList;
import java.util.List;

/**
 * 课程表
 */
public class Solution207_ {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // 先修课程对[0, 1]表示：想要学习课程0，你需要先完成课程1
        List<Integer>[] graph = new ArrayList[numCourses];
        // 邻接表数组：graph[i] 存放课程 i 的所有后置课程；此时槽位均为 null，下一步填充
        for (int i = 0; i < numCourses; i++) {
            graph[i] = new ArrayList<>();
        }
        // 给每个位置都放上一个 ArrayList
        for (int[] p : prerequisites) {
            graph[p[1]].add(p[0]);
        }
        // 数组的下标对应某一门课程的编号，ArrayList用来存储这个课程的后置课程的编号
        // 建边方向为 p[1] -> p[0]（先修课指向后修课），与输入中 [后修课, 先修课] 的顺序相反
        // 这样 DFS 沿出边（后置课程）遍历即可
        int[] colors = new int[numCourses];
        // 3种颜色：0 = 未访问；1 = 在当前 DFS 递归栈中；2 = 已回溯完成，其可达部分无环
        for (int i = 0; i < numCourses; i++) {
            if (colors[i] == 0 && dfs(i, graph, colors)) {
                return false; // 存在环，这些课程无法全部修完
            }
        }
        return true; // 整个图无环，所有课程可以修完
    }

    private boolean dfs(int x, List<Integer>[] g, int[] colors) {
        colors[x] = 1; // 标记为正在访问
        for (int y : g[x]) {
            if (colors[y] == 2) continue; // y 已完成，其可达部分无环，这条边不会导致环，跳过
            else if (colors[y] == 1) return true; // 访问到正在访问的节点了，说明已经有环产生了
            else if (colors[y] == 0 && dfs(y, g, colors)) return true; // 未访问则递归检查；若 y 的后继中发现环，立即向上返回 true
        }
        colors[x] = 2; // x 的后继全部处理完且未发现环，标记为已完成
        return false;
    }
}

/*
这题好难。。
 */
