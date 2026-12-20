import java.util.*;
class Solution {
    List<List<Integer>> ans;
    public List<List<Integer>> subsets(int[] nums) {
        ans = new ArrayList<>();
        for(int i = 0; i <= nums.length; i++) {
            recursion(i, 0, nums, new ArrayList<>());
        }
        return ans;
    }

    void recursion(int left, int idx, int[] nums, List<Integer> li) {
        if(left == 0) {
            ans.add(new ArrayList<>(li));
            return;            
        }

        for(int i = idx; i < nums.length; i++) {
            li.add(nums[i]);
            recursion(left -1, i + 1, nums, li);
            li.remove(li.size() - 1);
        }
    }
}