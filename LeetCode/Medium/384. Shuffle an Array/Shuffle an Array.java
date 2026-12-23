import java.util.*;

class Solution {
    int[] origin;
    int[] mix;
    Random ran;
    public Solution(int[] nums) {
        origin = nums;
        mix = Arrays.copyOf(nums, nums.length);
    }
    
    public int[] reset() {
        return origin;
    }
    
    public int[] shuffle() {
        Random random = new Random();

        for(int i = mix.length - 1; i > 0; i--) {
            int idx = random.nextInt(i + 1);
            int tmp = mix[i];
            mix[i] = mix[idx];
            mix[idx] = tmp;
        }

        return mix;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */