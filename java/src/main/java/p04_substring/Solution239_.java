package p04_substring;

/**
 * 滑动窗口最大值
 */
public class Solution239_ {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        int[] queue = new int[n];
        int head = 0, tail = -1;

        for (int i = 0; i < n; i++) {
            while (head <= tail && nums[queue[tail]] <= nums[i]) {
                tail--;
            }
            queue[++tail] = i;

            int left = i - k + 1;
            if (queue[head] < left) {
                head++;
            }

            if (left >= 0) {
                ans[left] = nums[queue[head]];
            }
        }

        return ans;
    }
}

/*
维护一个双端队列，这个队列中只存原数组的下标，从队首到队尾严格按照下标对应的数字大小递减
规则1：如果后来的数字大于队尾，则让队尾依次出队，最后把后来的数字替换为队尾；
规则2：如果队首的数字过期了（根据下标判断），则队首出队；
按照这个逻辑，队首的就只能是当前数值最高的数在原数组中对应的下标。
 */
