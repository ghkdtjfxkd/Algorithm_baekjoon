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
    Map<Integer, List<Integer>> map = new HashMap<>();

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        recursion(root, 0);

        for(int i = 0; i < map.keySet().size(); i++) {
            if(i % 2 == 0) ans.add(map.get(i));
            else {
                List<Integer> li = new ArrayList<>(map.get(i));
                Collections.reverse(li);
                ans.add(li);
            }
        }
        return ans;
    }

    void recursion(TreeNode cur, int level) {
        if(cur == null) return;

        map.computeIfAbsent(level, k -> new ArrayList<>()).add(cur.val);
        recursion(cur.left, level + 1);
        recursion(cur.right, level + 1);
    }
}