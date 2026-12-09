package p15_dynamic_programming;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 最长有效括号
 */
public class Solution32 {
    public int longestValidParentheses(String s) {
        char[] str = s.toCharArray();
        int n = str.length;

        boolean[] isValid = new boolean[n];

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (str[i] == '(') {
                stack.push(i);
            }
            if (str[i] == ')' && !stack.isEmpty()) {
                int index = stack.peek();
                if (str[index] == '(') {
                    stack.pop();
                    isValid[index] = true;
                    isValid[i] = true;
                }
            }
        }

        int ans = 0;
        int res = 0;
        for (boolean b : isValid) {
            if (b) {
                res++;
                ans = Math.max(ans, res);
            } else res = 0;
        }

        return ans;
    }
}
