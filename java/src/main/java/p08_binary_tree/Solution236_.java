package p08_binary_tree;

/**
 * 二叉树的最近公共祖先
 */
public class Solution236_ {
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root; // 终止条件
        TreeNode left = lowestCommonAncestor(root.left, p, q); // 如果左边存在
        TreeNode right = lowestCommonAncestor(root.right, p, q); // 如果右边存在
        if (left != null && right != null) return root; // 左边右边都存在
        return left == null ? right : left; // 哪边存在就去哪边
    }
}
