package p02_two_pointers;

/**
 * 接雨水
 */
public class Solution42 {
    public int trap(int[] height) {
        int size = height.length;
        int[] leftMax = new int[size];
        int[] rightMax = new int[size];

        if (size < 3) return 0;

        leftMax[0] = height[0];
        for (int i = 1; i < size; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        rightMax[size - 1] = height[size - 1];
        for (int i = size - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        int ans = 0;

        for (int i = 0; i < size; i++) {
            int max = Math.min(leftMax[i], rightMax[i]); //注意这里是min
            int water = max - height[i];
            ans += water;
        }

        return ans;
    }
}

