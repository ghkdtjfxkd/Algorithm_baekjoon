import java.util.*;

class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {

        for(int i = 0; i < nums.length; i++) {
            List<Integer> cur = new ArrayList<>();

            cur.add(nums[i]);
            recursion(cur, nums.length - 1, nums);
        }
        return ans;
    }

    void recursion(List<Integer> cur, int left, int[] nums) {
        if(left == 0) {
            ans.add(new ArrayList<>(cur));
            return;
        }

        for(int i = 0; i < nums.length; i++) {
            List<Integer> set = new ArrayList<>(cur);
            if(set.contains(nums[i])) {
                continue;
            }
            set.add(nums[i]);
            recursion(set, left - 1, nums);
        }
    }
}