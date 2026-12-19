import java.util.*;

class Solution {
    List<List<Integer>> tri;
    public List<List<Integer>> generate(int numRows) {
        tri = new ArrayList<>();

        fill(1, numRows);
        return tri;
    }

    void fill(int cur, int target) {
        if(cur > target) {
            return;
        }

        Integer[] nums = new Integer[cur];
        nums[0] = 1;
        if(cur == 1) {
            tri.add(Arrays.asList(nums));
        } else {
            nums[cur - 1] = 1;
            for(int i = 1; i < nums.length -1; i++) {
                nums[i] = tri.get(cur - 2).get(i) + tri.get(cur - 2).get(i - 1);
            }
            tri.add(Arrays.asList(nums));
        }
        fill(cur + 1, target);
    }
}