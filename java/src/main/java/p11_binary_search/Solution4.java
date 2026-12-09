package p11_binary_search;

/**
 * 寻找两个正序数组的中位数
 */
public class Solution4 {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) return findMedianSortedArrays(nums2, nums1);

        int m = nums1.length;
        int n = nums2.length;

        int half = (m + n + 1) / 2; // 为奇数时多给一位
        int left = 0, right = m;

        while (left <= right) {
            int i = left + (right - left) / 2;
            int j = half - i;

            int l1 = i == 0 ? Integer.MIN_VALUE : nums1[i - 1];
            int r1 = i == m ? Integer.MAX_VALUE : nums1[i];
            int l2 = j == 0 ? Integer.MIN_VALUE : nums2[j - 1];
            int r2 = j == n ? Integer.MAX_VALUE : nums2[j];

            if (l1 > r2) {
                right = i - 1;
            } else if (l2 > r1) {
                left = i + 1;
            } else {
                int max = Math.max(l1, l2);
                int min = Math.min(r1, r2);
                if ((m + n) % 2 == 0) return (double) (max + min) / 2.0;
                else return max;
            }
        }
        return 0.0;
    }
}

/*
双指针加二分
 */