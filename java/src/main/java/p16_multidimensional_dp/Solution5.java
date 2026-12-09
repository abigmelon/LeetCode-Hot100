package p16_multidimensional_dp;

import java.util.Arrays;

/**
 * 最长回文子串
 */
public class Solution5 {
    public String longestPalindrome(String s) {
        char[] str = s.toCharArray();
        int n = str.length;

        int ans_left = 0;
        int ans_right = 0;

        for (int i = 0; i < n; i++) {
            int l = i;
            int r = i;
            while (l >= 0 && r < n && str[l] == str[r]) {
                l--;
                r++;
            }
            if (r - l - 1 > ans_right - ans_left) {
                ans_left = l + 1;
                ans_right = r;
            }
        }

        for (int i = 0; i < n - 1; i++) {
            int l = i;
            int r = i + 1;
            while (l >= 0 && r < n && str[l] == str[r]) {
                l--;
                r++;
            }
            if (r - l - 1 > ans_right - ans_left) {
                ans_left = l + 1;
                ans_right = r;
            }
        }

        return s.substring(ans_left, ans_right);
    }
}
