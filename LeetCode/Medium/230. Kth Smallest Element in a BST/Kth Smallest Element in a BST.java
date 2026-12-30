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
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = root;
        int count = 0;

        while(cur != null || !st.isEmpty()) {
            while(cur != null) {
                st.push(cur);
                cur = cur.left;
            }

            cur = st.pop();
            count++;
            if(count == k) {
                return cur.val;
            }

            cur = cur.right;
        }
        return 0;
    }
}