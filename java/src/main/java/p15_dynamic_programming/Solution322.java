package p15_dynamic_programming;

import java.util.Arrays;

/**
 * 零钱兑换
 */
public class Solution322 {
    public int coinChange(int[] coins, int amount) {
        if (amount == 0) return 0;

        int n = coins.length;
        int[][] memo = new int[n][amount + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        int ans = dfs(n - 1, amount, coins, memo);

        return ans < Integer.MAX_VALUE / 2 ? ans : -1;
    }

    private int dfs(int index, int amount, int[] coins, int[][] memo) {
        if (index < 0) {
            return amount == 0 ? 0 : Integer.MAX_VALUE / 2;
        }
        if (memo[index][amount] != -1) return memo[index][amount];
        if (amount < coins[index]) return dfs(index - 1, amount, coins, memo);

        return memo[index][amount] = Math.min(dfs(index - 1, amount, coins, memo),
                dfs(index, amount - coins[index], coins, memo) + 1);
    }
}

/*
创建一个记忆数组，入口是n - 1
这是一个从高往低遍历的过程。
1.终止条件：
如果从高往低遍历到负数了，那就直接return
如果当前的amount刚好是0，那就return 0；如果不是0，那就用Integer.MAX_VALUE / 2做一个标记；
如果当前遍历的数组不是-1，那说明这一块已经计算过了，直接return；
如果入口比总的amount还大，那就把入口-1，然后重新遍历

2.选还是不选？
return两者之间的最小值。
 */
