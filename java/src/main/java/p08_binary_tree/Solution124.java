package p08_binary_tree;

/**
 * 二叉树中的最大路径和
 */
public class Solution124 {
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

    private int ans;

    public int maxPathSum(TreeNode root) {
        ans = root.val;
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) return 0;
        int left = dfs(root.left);
        int right = dfs(root.right);
        ans = Math.max(ans, left + right + root.val);
        return Math.max(Math.max(left, right) + root.val, 0);
    }
}

/*
和之前某个题（好像是求直径）的思路很像，都是需要链长
链长小于0的时候就没意义了，直接计为0
注意一开始要记得初始化ans，也可以直接给一个Integer的最小值
 */