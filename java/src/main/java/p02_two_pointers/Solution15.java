package p02_two_pointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 三数之和
 */
public class Solution15 {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            // 第一个数去重
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            // 排序后，如果第一个数已经大于 0，后面不可能凑成 0
            if (nums[i] > 0) {
                break;
            }
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum < 0) {
                    left++;
                } else if (sum > 0) {
                    right--;
                } else {
                    res.add(Arrays.asList(
                            nums[i],
                            nums[left],
                            nums[right]
                    ));

                    // 移动指针，避免死循环
                    left++;
                    right--;

                    // 第二个数去重
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }

                    // 第三个数去重
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                }
            }
        }

        return res;
    }
}

