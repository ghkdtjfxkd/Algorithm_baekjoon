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
    public boolean isSymmetric(TreeNode root) {
        return checkDepth(root.left, root.right);
    }

    boolean checkDepth(TreeNode l, TreeNode r) {
        if(l == null && r == null) return true;

        if(l == null && r != null) return false;
        if(l != null && r == null) return false;

        return l.val == r.val &&
         checkDepth(l.left, r.right) && 
         checkDepth(l.right, r.left);
    }
}