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
import java.util.*;

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> st = new ArrayDeque<>();
        st.push(root);
        
        while(st.peek().left != null) {
            st.push(st.peek().left);
        }

        int left = k;
        while(!st.isEmpty()) {
            TreeNode cur = st.pop();
            left--;

            if(left == 0) {
                return cur.val;
            }

            if(cur.right != null) {
                st.push(cur.right);

                while(st.peek().left != null) {    
                    st.push(st.peek().left);
                }
            }
        }

        return root.val;
    }
}