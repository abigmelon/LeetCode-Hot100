package p14_greedy;

/**
 * 买卖股票的最佳时机
 */
public class Solution121 {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] pre = new int[n];
        pre[0] = prices[0];
        int max = 0;

        for (int i = 1; i < n; i++) {
            pre[i] = Math.min(pre[i - 1], prices[i]);
            max = Math.max(max, prices[i] - pre[i]);
        }

        return max;
    }
}
