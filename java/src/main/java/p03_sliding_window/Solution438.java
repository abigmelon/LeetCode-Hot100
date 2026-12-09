package p03_sliding_window;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 找到字符串中所有字母异位词
 */
public class Solution438 {
    public List<Integer> findAnagrams(String s, String p) {
        char[] str_s = s.toCharArray();
        char[] str_p = p.toCharArray();

        Arrays.sort(str_p);
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i + p.length() <= s.length(); i++) {
            char[] cur = Arrays.copyOfRange(str_s, i, i + p.length());
            Arrays.sort(cur);
            if (Arrays.equals(cur, str_p)) {
                ans.add(i);
            }
        }

        return ans;
    }
}

