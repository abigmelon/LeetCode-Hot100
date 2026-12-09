package p05_array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 合并区间
 */
public class Solution56_ {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> ans = new ArrayList<>();
        for (int[] p : intervals) {
            int curSize = ans.size();
            if (curSize > 0 && p[0] <= ans.get(curSize - 1)[1]) {
                ans.get(curSize - 1)[1] = Math.max(ans.get(curSize - 1)[1], p[1]);
            } else {
                ans.add(new int[]{p[0], p[1]});
            }
        }
        return ans.toArray(new int[ans.size()][2]);
    }
}

/*
数组大小不确定，所以先建一个List，最后再转数组
关键在于先给样例排序，排序标准是左端点的大小
从小到大排好之后，就可以开始遍历了，有重复就合并，没重复就新增
注意复习一些语法，比如对于List这种实现类，要调某个元素的时候是get，不是直接写中括号
 */

