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
    // recursive
    public boolean isValidBST(TreeNode root) {
        return isValidBSTRec(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public boolean isValidBSTRec(TreeNode root, int min, int max) {
        if (root == null) return true;
        if ((root.val >= max) || (root.val <= min)) return false;

        if (root.left != null) {
            if (!isValidBSTRec(root.left, min, root.val)) return false;
        }
        if (root.right != null) {
            if (!isValidBSTRec(root.right, root.val, max)) return false;
        }
        return true;
    }

}
