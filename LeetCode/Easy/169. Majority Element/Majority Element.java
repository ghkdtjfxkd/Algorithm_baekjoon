import java.util.*;

class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> counts = new HashMap<>();

        for(int i : nums) counts.merge(i, 1, Integer::sum);

        int max = 0;
        int ans = 0;
        for(int k : counts.keySet()) {
            if(counts.get(k) > max) {
                max = counts.get(k);
                ans = k;
            }
        }
        return ans;
    }
}