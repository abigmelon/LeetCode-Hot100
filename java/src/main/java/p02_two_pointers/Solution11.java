package p02_two_pointers;

/**
 * 盛最多水的容器
 */
public class Solution11 {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;

        int ans = 0;
        while (left < right) {
            int width = right - left;
            int area = Math.min(height[left], height[right]) * (right - left);
            ans = Math.max(area, ans);

            if (height[left] < height[right]) {
                left++;
            } else right--;
        }

        return ans;
    }
}

