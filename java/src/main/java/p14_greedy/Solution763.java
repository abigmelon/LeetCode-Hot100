package p14_greedy;

import java.util.ArrayList;
import java.util.List;

/**
 * 划分字母区间
 */
public class Solution763 {
    public List<Integer> partitionLabels(String s) {
        char[] str = s.toCharArray();
        int n = s.length();
        int[] last = new int[26];

        for (int i = 0; i < n; i++) {
            last[str[i] - 'a'] = i;
        }

        List<Integer> res = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < n; i++) {
            end = Math.max(end, last[str[i] - 'a']);

            if (end == i) {
                res.add(end - start + 1);
                start = end + 1;
            }
        }
        return res;
    }
}

/*
这个问题有点像合并区间，也有点像搭桥
首先遍历一遍字符串，获取每一个字母最后出现的位置
然后再遍历一遍，把end更新为当前end和当前遍历到的字母最后出现位置的下标的最大值
只要这个最大值等于当前的下标，就说明可以在这里进行一次截断
然后把start更新为end + 1，继续处理之后的部分
 */
