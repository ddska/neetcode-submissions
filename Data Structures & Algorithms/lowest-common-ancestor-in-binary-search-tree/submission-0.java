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
        // run search for p and q. 
        // once the search split into different subtrees, it's the result
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode n = queue.poll();
            if (n.val > q.val && n.val > p.val) {
                if (n.left != null) {
                    queue.offer(n.left);
                }
            } else if (n.val < q.val && n.val < p.val) {
                if (n.right != null) {
                    queue.offer(n.right);
                }
            } else return n;
        }
        return root;
        
    }
}
