package p08_binary_tree;

import java.util.Arrays;

/**
 * 从前序与中序遍历序列构造二叉树
 */
public class Solution105_ {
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

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        if (n == 0) return null;
        int leftSize = findIndex(inorder, preorder[0]);

        int[] pre1 = Arrays.copyOfRange(preorder, 1, leftSize + 1);
        int[] pre2 = Arrays.copyOfRange(preorder, leftSize + 1, n);
        int[] in1 = Arrays.copyOfRange(inorder, 0, leftSize);
        int[] in2 = Arrays.copyOfRange(inorder, leftSize + 1, n);

        TreeNode left = buildTree(pre1, in1);
        TreeNode right = buildTree(pre2, in2);

        return new TreeNode(preorder[0], left, right);
    }

    private int findIndex(int[] a, int x) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == x) {
                return i;
            }
        }
        return -1;
    }
}

/*
终止条件：数组里没有数字可以用了
拆开数组，然后分别递归去做
最后构建一个TreeNode并返回
 */
