package p10_backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 分割回文串
 */
public class Solution131 {
    public List<List<String>> partition(String s) {
        List<String> path = new ArrayList<>();
        List<List<String>> ans = new ArrayList<>();
        dfs(0, 0, s, path, ans);
        return ans;
    }

    // 现在从 start 开始到 n-1 是未被分割的部分
    // 当前位于下标 i，现在讨论在下标 i 和 i+1 之间是否要进行一次分割
    private void dfs(int i, int start, String s, List<String> path, List<List<String>> ans) {
        // 下标已经遍历到了最后，说明这一轮讨论已经完毕了，把答案加入进去
        if (i == s.length()) {
            ans.add(new ArrayList<>(path));
            return;
        }

        // 现在分为两种情况：第一种情况是要在这里分割一次；第二种情况是不在这里分割。
        // 不在这里分割的前提是下标还没有跑到最后一位。如果下标跑到最后一位了，那就必须进行一次分割。
        if (i < s.length() - 1) {
            dfs(i + 1, start, s, path, ans);
        }

        // 如果分割的话，就会得到一个子串。如果这个子串是回文串，那我们就把子串加进去。
        if (isPalindrome(s, start, i)) {
            path.add(s.substring(start, i + 1));
            // 现在处理未被分割的部分，从 i+1 开始
            dfs(i + 1, i + 1, s, path, ans);
            // 这一步是回溯
            path.removeLast();
        }
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }
}
