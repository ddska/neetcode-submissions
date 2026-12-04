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

    int idx = 0;
    Map<Integer, Integer> pos = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        
        for (int i = 0; i < inorder.length; i++) {
            pos.put(inorder[i], i);
        }
        return buildTree(preorder, 0, preorder.length - 1);
    }

    private TreeNode buildTree(int[] preorder, int l, int r) {
        if (l > r) return null;
        int rootVal = preorder[idx];
        idx++;
        int mid = pos.get(rootVal);
        TreeNode root = new TreeNode(rootVal);
        root.left = buildTree(preorder, l, mid - 1);
        root.right = buildTree(preorder, mid + 1, r);
        return root;
    }
}
