package p15_dynamic_programming;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 单词拆分
 */
public class Solution139 {

    /*
    这显然不是一个好办法，时间复杂度爆了
    自己想出来的办法能是什么好办法？
     */
    public boolean wordBreak(String s, List<String> wordDict) {
        int maxLen = 0;
        for (String word : wordDict) {
            maxLen = Math.max(maxLen, word.length());
        }

        return dfs(s, 0, wordDict, maxLen);
    }

    private boolean dfs(String s, int index, List<String> wordDict, int maxLen) {
        if (index == s.length()) return true;

        for (int i = index; i <= index + maxLen && i < s.length(); i++) {
            String word = s.substring(index, i + 1);
            for (String d : wordDict) {
                if (d.equals(word) && dfs(s, i + 1, wordDict, maxLen)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean wordBreak1(String s, List<String> wordDict) {
        int maxLen = 0;
        for (String word : wordDict) {
            maxLen = Math.max(maxLen, word.length());
        }

        Set<String> words = new HashSet<>(wordDict);

        int n = s.length();
        int[] memo = new int[n + 1];

        Arrays.fill(memo, -1);
        return dfs1(n, maxLen, s, words, memo) == 1;
    }

    private int dfs1(int index, int maxLen, String s, Set<String> wordDict, int[] memo) {
        if (index == 0) {
            return 1;
        }
        if (memo[index] != -1) {
            return memo[index];
        }
        for (int j = index - 1; j >= Math.max(index - maxLen, 0); j--) {
            if (wordDict.contains(s.substring(j, index)) && dfs1(j, maxLen, s, wordDict, memo) == 1) {
                return memo[index] = 1;
            }
        }
        return memo[index] = 0;
    }
}

/*
如何降低时间复杂度？
原先的方法每一次都对完整的wordDict进行了遍历，这显然是很不方便的
java.util.HashSet有一个接受Collection的构造器
Set<String> words = new HashSet<>(wordDict)
通过这种方式可以把List转成Set，这样查询的时间就变成了O(1)
仍旧是使用记忆数组的方法来进行遍历
从尾部开始遍历，如果遍历到index == 0就说明遍历完了，直接返回
如果当前位置不是-1，说明已经计算过了，直接返回当前值
然后就是使用substring进行遍历，注意遍历的双重条件
最后如果什么都不符合就返回0
 */
