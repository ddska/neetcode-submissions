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
    //Breadth First Search
    public TreeNode invertTree(TreeNode root) {
        if ((root == null) || (root.left == null && root.right == null)) return root;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode n = queue.poll();
            TreeNode left = n.left;
            TreeNode right = n.right;
            if (left != null) {
                queue.offer(left);

            }
            if (right != null) {
                queue.offer(right);
            }
            n.left = right;
            n.right = left;
        }
        return root;
    }
}
