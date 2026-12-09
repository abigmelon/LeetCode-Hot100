package p08_binary_tree;

import com.sun.source.tree.Tree;

/**
 * 将有序数组转换为二叉搜索树
 */
public class Solution108 {
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        return dfs(nums, 0, nums.length); // 左闭右开
    }

    private TreeNode dfs(int[] nums, int left, int right) {
        if (left >= right) return null;
        int mid = (left + right) / 2;
        return new TreeNode(nums[mid], dfs(nums, left, mid), dfs(nums, mid + 1, right));
    }
}

/*
看到深度优先想递归，看到广度优先想队列
已知中间的那个数肯定会成为根节点，把左右两边分开递归处理就好
 */
