package p05_array;

/**
 * 除自身以外数组的乘积
 */
public class Solution238 {
    public int[] productExceptSelf(int[] nums) {
        int size = nums.length;
        int[] pre = new int[size];
        int[] sub = new int[size];
        pre[0] = 1;
        sub[size - 1] = 1;
        for (int i = 1; i < size; i++) {
            pre[i] = pre[i - 1] * nums[i - 1];
        }
        for (int i = size - 2; i >= 0; i--) {
            sub[i] = sub[i + 1] * nums[i + 1];
        }
        int[] ans = new int[size];
        for (int i = 0; i < size; i++) {
            ans[i] = pre[i] * sub[i];
        }
        return ans;
    }
}

