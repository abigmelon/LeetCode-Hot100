package p08_binary_tree;

/**
 * 验证二叉搜索树
 */
public class Solution98_ {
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

    public boolean isValidBST(TreeNode root) {
        return dfs(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean dfs(TreeNode root, long lower, long upper) {
        if (root == null) return true;
        if (root.val <= lower || root.val >= upper) return false;
        return dfs(root.left, lower, root.val) && dfs(root.right, root.val, upper);
    }
}

/*
注意！这个题目要保留祖先节点留下来的限制
最大值或者最小值先天就被先定下来了，这种限定条件比父节点的值更加严格
然后这个题目还会卡int范围，最好用long做
 */
