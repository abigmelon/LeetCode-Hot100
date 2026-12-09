package p03_sliding_window;

/**
 * 无重复字符的最长子串
 */
public class Solution3 {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int[] exist = new int[128];
        int ans = 0;
        int left = 0, right = 0;

        char[] str = s.toCharArray();

        while (right < n) { //注意这里是while
            if (exist[str[right]] == 0) {
                exist[str[right]] = 1;
                right++;
            } else {
                while (left < right && exist[str[right]] != 0) {
                    exist[str[left]] = 0;
                    left++;
                }
            }

            int cur_len = right - left;
            ans = Math.max(ans, cur_len);
        }

        return ans;
    }
}

