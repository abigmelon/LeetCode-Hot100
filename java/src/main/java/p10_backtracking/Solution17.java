package p10_backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 电话号码的字母组合
 */
public class Solution17 {
    private final String[] telephone = new String[]{"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        int n = digits.length();
        if (n == 0) return new ArrayList<>();

        List<String> res = new ArrayList<>();
        char[] path = new char[n];

        dfs(0, res, path, digits.toCharArray());

        return res;
    }

    private void dfs(int i, List<String> res, char[] path, char[] digits) {
        if (i == digits.length) {
            res.add(new String(path));
            return;
        }

        String delta = telephone[digits[i] - '0'];

        for (char c: delta.toCharArray()) {
            path[i] = c; // 这里直接覆盖就好了，不用出队入队
            dfs(i + 1, res, path, digits);
        }
    }
}
