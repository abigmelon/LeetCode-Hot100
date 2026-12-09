package p10_backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 括号生成
 */
public class Solution22 {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        char[] path = new char[n * 2];
        dfs(0, 0, n, path, ans);
        return ans;
    }

    private void dfs(int left, int right, int n, char[] path, List<String> ans) {
        if (right == n) {
            ans.add(new String(path));
            return;
        }
        if (left < n) { // 可以填左括号
            path[left + right] = '(';
            dfs(left + 1, right, n, path, ans);
        }
        if (right < left) { // 可以填右括号
            path[left + right] = ')';
            dfs(left, right + 1, n, path, ans);
        }
    }
}

/*
对于这类字符串的问题，你可以通过直接覆盖来代替回溯的那一步。

整体的逻辑：
什么时候可以填左：只要左括号数量小于n就行。
什么时候可以填右：只要右括号数量小于左括号就行。
 */
