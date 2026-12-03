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
    //BFS (irerative, stack)
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        Deque<Pair<TreeNode, Integer>> stack = new ArrayDeque<>();
        stack.push(new Pair<>(root, 1));
        int maxDepth = 0;
        while (!stack.isEmpty()) {
            Pair<TreeNode, Integer> p = stack.pop();
            int depth = p.getValue();
            maxDepth = Math.max(maxDepth, depth);
            TreeNode n = p.getKey();
            if (n.left != null) {
                stack.push(new Pair<>(n.left, depth + 1));
            }
            if (n.right != null) {
                stack.push(new Pair<>(n.right, depth + 1));
            }
        }
        return maxDepth;
    }
}
