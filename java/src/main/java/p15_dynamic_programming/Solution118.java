package p15_dynamic_programming;

import java.util.ArrayList;
import java.util.List;

/**
 * 杨辉三角
 */
public class Solution118 {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        if (numRows == 0) return res;
        res.add(List.of(1));
        if (numRows == 1) return res;

        for (int i = 1; i < numRows; i++) {
            List<Integer> cur = new ArrayList<>(i + 1);

            cur.add(1);

            for (int j = 1; j < i; j++) {
                cur.add(res.get(i - 1).get(j - 1) + res.get(i - 1).get(j));
            }

            cur.add(1);

            res.add(cur);
        }

        return res;
    }
}

/*
第一位和最后一位单独拎出来add，其他就是根据上一行来
这种题下标很容易错，一定注意了
 */
