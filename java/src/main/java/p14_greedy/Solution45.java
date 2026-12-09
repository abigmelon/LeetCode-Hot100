package p14_greedy;

/**
 * 跳跃游戏 II
 */
public class Solution45 {
    public int jump(int[] nums) {
        int ans = 0;
        int curEnd = 0;
        int nxtEnd = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            nxtEnd = Math.max(nxtEnd, i + nums[i]);
            if (i == curEnd) {
                curEnd = nxtEnd;
                ans++;
            }
        }

        return ans;
    }
}

/*
1. 记录当前可以到达的最远距离
2. 如果当前遍历的下标已经达到了最远的距离，就扩充一次，ans++
 */
