package p08_binary_tree;

/**
 * 路径总和 III
 */
public class Solution437_ {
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

    public int pathSum(TreeNode root, int targetSum) {
        ans = 0;
        dfs2(root, targetSum);
        return ans;
    }

    private int ans;

    private void dfs(TreeNode root, long targetSum) {
        if (root == null) return;
        if (root.val == targetSum) {
            ans++;
        }
        targetSum -= root.val;
        dfs(root.left, targetSum);
        dfs(root.right, targetSum);
    }

    private void dfs2(TreeNode root, int targetSum) {
        if (root == null) return;
        dfs(root, (long) targetSum);
        dfs2(root.left, targetSum);
        dfs2(root.right, targetSum);
    }

}
