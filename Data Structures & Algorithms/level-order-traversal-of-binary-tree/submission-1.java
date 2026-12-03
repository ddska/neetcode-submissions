/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    //recursive
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        levelOrder(root, result, 0);
        return result;
        
    }

    public void levelOrder(TreeNode root, List<List<Integer>> list, int level) {
        if (root == null) return;
        while (list.size() < level + 1) {
            list.add(new ArrayList<>());
        }
        list.get(level).add(root.val);
        if (root.left != null) {
            levelOrder(root.left, list, level + 1);
        }
        if (root.right != null) {
            levelOrder(root.right, list, level + 1);
        }
    }
}
