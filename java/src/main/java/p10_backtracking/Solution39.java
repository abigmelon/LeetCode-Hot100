package p10_backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 组合总和
 */
public class Solution39 {
    public List<List<Integer>> combinationSum(int[] candidates,
                                              int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        Arrays.sort(candidates);
        dfs(candidates, 0, res, path, target);

        return res;
    }

    private void dfs(int[] candidates, int start, List<List<Integer>> res,
                     List<Integer> path, int target) {
        if (target == 0) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > target) {
                break;
            }

            path.addLast(candidates[i]);

            // 传入 i，表示当前数字可以重复使用；传入 i + 1 则不能重复使用。
            dfs(candidates, i, res, path, target - candidates[i]);

            // 撤销当前层的选择，恢复进入这一层之前的 path 状态。
            path.removeLast();
        }
    }
}

/*
选择，递归，撤销
这道题通过先对数组排序可以实现剪枝（小的都超过了那大的肯定也不行，直接break）
多传一个start可以避免重复的情况出现
 */