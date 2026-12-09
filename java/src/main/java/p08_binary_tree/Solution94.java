package p08_binary_tree;

import java.util.ArrayList;
import java.util.List;

/**
 * 二叉树的中序遍历
 */
public class Solution94 {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        dfs(ans, root);
        return ans;
    }

    private void dfs(List<Integer> ans, TreeNode node) {
        if (node == null) return;
        dfs(ans, node.left);
        ans.add(node.val);
        dfs(ans, node.right);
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
复习一下二叉树的前序遍历，中序遍历和后序遍历：
if (node == null) return;
dfs(ans, node.left);  1
ans.add(node.val);  这是中序遍历，移到1就是前序，移到3就是后序
dfs(ans, node.right);  3

前序遍历：根-左-右。先获取根节点值，再访问根的左子树，最后访问根的右子树。
中序遍历：左-根-右。先访问根的左子树，再获取根节点值，最后访问根的右子树。
后序遍历：左-右-根。先访问根的左子树，再访问根的右子树，最后获取根节点值。
 */
