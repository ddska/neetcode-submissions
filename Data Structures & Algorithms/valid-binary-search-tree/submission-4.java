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
    // BFS
    private record NodeBounds(TreeNode node, long min, long max) {}
    
    public boolean isValidBST(TreeNode root) {
        
        Queue<NodeBounds> q = new LinkedList<>();
        q.add(new NodeBounds(root,  Long.MIN_VALUE, Long.MAX_VALUE));
        while (!q.isEmpty()) {
            NodeBounds nb = q.poll();
            TreeNode n = nb.node;
            long min = nb.min;
            long max = nb.max;
            
            if (n == null) continue;
            if ((n.val >= max) || (n.val <= min)) return false;

            if (n.left != null) {
                q.add(new NodeBounds(n.left, min, n.val));
            }
            if (n.right != null) {
                q.add(new NodeBounds(n.right, n.val, max));
            }
        }
        return true;
    }
}
