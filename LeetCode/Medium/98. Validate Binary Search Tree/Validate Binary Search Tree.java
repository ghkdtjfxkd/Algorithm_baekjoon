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
    public boolean isValidBST(TreeNode root) {
        return isValidSubTree(root.left, Long.MIN_VALUE, root.val) &&
         isValidSubTree(root.right, root.val, Long.MAX_VALUE);
    }

    boolean isValidSubTree(TreeNode root, long start, long end) {
        if(root == null) return true;

        boolean isValid = start < root.val && end > root.val;

        if(isValid) {
            return isValidSubTree(root.left, start, root.val) &&
         isValidSubTree(root.right, root.val, end);
        }
        return false;
    }
}