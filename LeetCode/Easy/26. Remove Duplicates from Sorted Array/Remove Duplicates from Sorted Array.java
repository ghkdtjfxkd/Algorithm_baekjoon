import java.util.*;

class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> se = new LinkedHashSet<>();
        for(int i : nums) se.add(i);

        List<Integer> li = new ArrayList<>(se);

        for(int i = 0; i < se.size(); i++) {
            nums[i] = li.get(i);
        }

        return se.size();
    }
}