package p08_binary_tree;

/**
 * 对称二叉树
 */
public class Solution101_ {
    public boolean isSymmetric(TreeNode root) {
        return isSameTree(root.left, root.right);
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) {
            return p == q;
        }

        return p.val == q.val && isSameTree(p.left, q.right) && isSameTree(p.right, q.left);
    }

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
}

/*
这个题目的递归发生了一些变化：
终止条件 → 递归分解 → 合并子问题结果并返回。

终止条件：
由于可能涉及到左子节点存在而右子节点为null这样的情况，先加入第一步判断：
如果有为null的子节点，判断这两个是不是都是null。
如果都是，直接返回true；如果只有一个是，直接返回null。

p.val == q.val && isSameTree(p.left, q.right) && isSameTree(p.right, q.left)
1.要保证两个对称节点对应的val相同
2.左节点的左子树和右节点的右子树对称，左节点的右子树和右节点的左子树对称。（画画图就知道了）
 */

