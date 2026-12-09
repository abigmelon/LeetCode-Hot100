package p12_stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 每日温度
 */
public class Solution739 {
    public int[] dailyTemperatures(int[] temperatures) {
        int size = temperatures.length;
        int[] ans = new int[size];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = size - 1; i >= 0; i--) {
            int cur = temperatures[i];

            while (!stack.isEmpty() && cur >= temperatures[stack.peek()]) {
                stack.pop();
            }

            if (!stack.isEmpty()) {
                ans[i] = stack.peek() - i;
            }

            stack.push(i);
        }

        return ans;
    }
}

/*
从右往左考虑。
想象一下，对于temperatures = [73,74,75,71,69,72,76,73]，从右往左进行遍历
1. 73是最右边，ans[7]保持初始值0。把下标7压入栈。
2. 76 >= 栈顶的73，弹出下标7；此时栈为空，ans[6]保持初始值0。把下标6压入栈。
3. 72 < 栈顶的76，栈非空，距离是6-5=1，ans[5]=1。把下标5压入栈。
4. 69 < 栈顶的72，距离是5-4=1，ans[4]=1。把下标4压入栈。
5. 71 >= 栈顶的69，弹出下标4；此时栈顶是72，71 < 72，距离是5-3=2，ans[3]=2。把下标3压入栈。
6. 75 >= 栈顶的71，弹出下标3；75 >= 新的栈顶72，弹出下标5；此时栈顶是76，75 < 76，距离是6-2=4，ans[2]=4。把下标2压入栈。
7. 74 < 栈顶的75，距离是2-1=1，ans[1]=1。把下标1压入栈。
8. 73 < 栈顶的74，距离是1-0=1，ans[0]=1。把下标0压入栈。
最后得到ans = [1,1,4,2,1,1,0,0]。

栈里存的是下标，从栈顶到栈底，温度是严格递增的，所以栈顶就是离当前下标最近、又比当前温度高的候选。
栈顶温度小于等于当前温度时就要弹掉：它既不如当前这天暖，又比当前这天远，之后永远不会再成为答案。
弹到栈顶比当前温度高为止，栈顶就是右边第一个更暖的日子，下标差就是需要等待的天数；如果栈被弹空了，说明右边没有更暖的日子，答案保持0。
这里用的是 >=，所以温度相同也会被弹掉，因为题目要求的是严格更高的温度。
每个下标最多进栈一次、出栈一次，所以时间复杂度O(n)，空间复杂度O(n)。
 */
