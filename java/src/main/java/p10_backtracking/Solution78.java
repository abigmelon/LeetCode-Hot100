package p10_backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 子集
 */
public class Solution78 {
    public List<List<Integer>> subsets(int[] nums) {
        int length = nums.length;
        int size = 1 << length;
        List<List<Integer>> res = new ArrayList<>();
        int[] exist = new int[length];
        for (int i = 0; i < size; i++) {
            List<Integer> list = new ArrayList<>();
            for (int j = 0; j < length; j++) {
                if (((i >> j) & 1) == 1) {
                    list.add(nums[j]);
                }
            }
            res.add(list);
        }
        return res;
    }

    public List<List<Integer>> subsets1(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        dfs(0, nums, list, res);
        return res;
    }

    private void dfs(int cur_length, int[] nums, List<Integer> path, List<List<Integer>> res) {
        if (cur_length == nums.length) {
            // path 是一个引用变量；如果直接把 path 加入 res，
            // res 保存的会是同一个可变 List 对象。
            // 后续回溯时对 path 的修改也会影响已经保存的结果。
            // 这里创建一个新的 List，保存当前路径的快照。
            res.add(new ArrayList<>(path));
            return;
        }

        dfs(cur_length + 1, nums, path, res);

        path.add(nums[cur_length]);
        dfs(cur_length + 1, nums, path, res);

        path.removeLast();
    }
}

/*
位掩码枚举：一个长度为 n 的数组有 2^n 个子集。
用 i 的二进制表示一个子集；如果 i 的第 j 位是 1，就把 nums[j] 加入当前子集。
判断第 j 位是否为 1：先将 i 右移 j 位，再与 1 做按位与。

上面是位掩码枚举，这个题也可以用回溯法解决。
 */
