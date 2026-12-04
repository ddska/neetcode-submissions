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
    // DFS recursive
    public int kthSmallest(TreeNode root, int k) {
        int[] res = new int[2];
        res[0] = -1;
        res[1] = k;
        dfs(root, res);
        return res[0];
    }

    private void dfs(TreeNode n, int[] val) {
        // val[0] retult
        // val[1] k
        if (n == null) return;
        
        dfs(n.left, val);
        if (val[0] != -1) {
            return;
        }
        val[1] = val[1]-1;
        if (val[1] == 0) {
            val[0] = n.val;
            return;
        }
        
        dfs(n.right, val);
    }
}
