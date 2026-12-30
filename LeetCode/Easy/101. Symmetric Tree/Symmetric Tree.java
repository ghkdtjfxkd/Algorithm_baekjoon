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
    Map<Integer,List<Integer>> map;
    List<List<Integer>> right;
    
    public boolean isSymmetric(TreeNode root) {
        map = new HashMap<>();
        levels(root, 0);

        for(List<Integer> list : map.values()) {
            System.out.println(list);
            int mid = list.size() / 2;

            for(int i = 0; i < mid; i++) {
                if(list.get(i) != list.get(list.size() - 1 - i)) return false;
            }
        }
        return true;
    }

    public void levels (TreeNode cur, int level) {
        if(cur == null) {
            map.computeIfAbsent(level, k -> new ArrayList<>()).add(null);
            return;
        }
        map.computeIfAbsent(level, k -> new ArrayList<>()).add(cur.val);

        levels(cur.left, level + 1);
        levels(cur.right, level + 1);
    }
}