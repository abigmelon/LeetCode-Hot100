package p04_substring;

/**
 * 最小覆盖子串
 */
public class Solution76_ {
    public String minWindow(String s, String t) {
        char[] str_s = s.toCharArray();
        char[] str_t = t.toCharArray();
        int[] cnt_s = new int[128];
        int[] cnt_t = new int[128];

        for (char c : str_t) {
            cnt_t[c]++;
        }

        int left = -1, right = s.length();
        int cur_left = 0, cur_right = 0;
        for (; cur_right < s.length(); cur_right++) {
            cnt_s[str_s[cur_right]]++;
            while (canCover(cnt_s, cnt_t)) {
                if (cur_right - cur_left < right - left) {
                    left = cur_left;
                    right = cur_right;
                }
                cnt_s[str_s[cur_left]]--;
                cur_left++;
            }
        }

        return left == -1 ? "" : s.substring(left, right + 1);
    }

    private boolean canCover(int[] cnt_s, int[] cnt_t) {
        for (int i = 0; i < 128; i++) {
            if (cnt_s[i] < cnt_t[i]) return false; //注意这里的符号
        }
        return true;
    }
}

/*
同样是滑动窗口，但这题需要先从小往大，再从大往小滑
用一个大小为128的数组维护字母出现的数量，为了方便，定义一个canCover函数
当s的窗口满足条件时，右边不动，移动左边，获取到当前右端点对应的最小canCover情况
以此类推，用字符串的长度来维护左右端点的位置，最后用substring切割（注意是左闭右开）
 */
