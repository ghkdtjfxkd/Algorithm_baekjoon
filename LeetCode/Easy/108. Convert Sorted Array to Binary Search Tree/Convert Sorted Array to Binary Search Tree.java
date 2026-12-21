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
    public TreeNode sortedArrayToBST(int[] nums) {
        int rootIdx = (nums.length - 1) / 2;

        TreeNode root = new TreeNode(nums[rootIdx]);
        arrToBST(nums, root, 0, nums.length - 1);
        return root;
    }

    void arrToBST(int[] nums, TreeNode root, int start, int end) {
        if(root == null || start > end) return;

        int mid = (start + end) / 2;
        int leftIdx = (start + mid - 1) / 2;
        int rightIdx = (end + mid + 1) / 2;
        
        if(start <= mid - 1) {
            root.left = new TreeNode(nums[leftIdx]);
        }

        if(end >= mid + 1) {
            root.right = new TreeNode(nums[rightIdx]);
        }

        arrToBST(nums, root.left, start, mid - 1);
        arrToBST(nums, root.right, mid + 1, end);
    }
}