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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode n = root;
        while (n != null) {
            if (n.val > q.val && n.val > p.val) {
                if (n.left != null) {
                    n = n.left;
                }
            } else if (n.val < q.val && n.val < p.val) {
                if (n.right != null) {
                    n = n.right;
                }
            } else return n;
        }
        return n;
    }
}
