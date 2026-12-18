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

    Map<Integer, List<Integer>> levelVals = new LinkedHashMap<>();
    public List<List<Integer>> levelOrder(TreeNode root) {
        traversal(root, 1);
        return levelVals.values().stream().toList();
    }

    void traversal(TreeNode root, int level) {
        if(root == null) return;

        levelVals.computeIfAbsent(level, k -> new ArrayList<>()).add(root.val);
        
        traversal(root.left, level + 1);    
        traversal(root.right, level + 1);
    }
}