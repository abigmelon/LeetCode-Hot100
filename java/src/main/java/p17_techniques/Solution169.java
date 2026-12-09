package p17_techniques;

import java.util.HashMap;
import java.util.Map;

/**
 * 多数元素
 */
public class Solution169 {
    public int majorityElement(int[] nums) {
        int ans = 0;
        int value = 0;
        for (int num : nums) {
            if (value == 0) {
                ans = num;
                value = 1;
            }
            else if (ans == num) {
                value++;
            } else value--;
        }
        return ans;
    }
}
