import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> diffs = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int cur = nums[i];
            if(diffs.containsKey(target - cur)) {
                return new int[] {i, diffs.get(target - cur)};
            } else {
                diffs.put(cur, i);
            }
        }

        return new int[] {};        
    }
}