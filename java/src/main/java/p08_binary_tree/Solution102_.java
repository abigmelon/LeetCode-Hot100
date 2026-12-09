package p08_binary_tree;

import java.util.*;

/**
 * 二叉树的层序遍历
 */
public class Solution102_ {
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

    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) {
            return List.of(); // List.of() 用来快速创建
        }
        List<List<Integer>> ans = new ArrayList<>();
        List<TreeNode> nodes = List.of(root);
        while (!nodes.isEmpty()) {
            List<TreeNode> list = new ArrayList<>();
            List<Integer> tmp = new ArrayList<>(nodes.size());
            for (TreeNode node : nodes) {
                tmp.add(node.val);
                if (node.left != null) {
                    list.add(node.left);
                }
                if (node.right != null) {
                    list.add(node.right);
                }
            }
            ans.add(tmp);
            nodes = list;
        }
        return ans;
    } // 用2个数组实现了迭代

    public List<List<Integer>> levelOrder1(TreeNode root) {
        if (root == null) {
            return List.of();
        }
        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> tmp = new ArrayList<>(size);
            while (size-- > 0) {
                TreeNode node = queue.poll();
                tmp.add(node.val);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            ans.add(tmp);
        }
        return ans;
    } // 用1个队列实现了迭代，我感觉这种方法更好
}
