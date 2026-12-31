class Solution {
    public int singleNumber(int[] nums) {
        int cur = 0;
        for(int i : nums) cur ^= i;
        return cur;
    }
}