package p08_binary_tree;

/**
 * 翻转二叉树
 */
public class Solution226_ {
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

    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode left = invertTree(root.left);
        TreeNode right = invertTree(root.right);
        root.left = right;
        root.right = left;
        return root;
    }
}

/*
终止条件 → 递归分解 → 合并子问题结果并返回。

终止条件：root == null
这是为了防止接下来访问root的左右根节点时发生空指针异常

递归分解：
左边invert一下，右边invert一下

合并子问题结果并返回：
把new出来的left给right，right给left，最后return根节点就好。
 */

