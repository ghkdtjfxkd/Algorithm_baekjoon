class Solution {
    public int removeDuplicates(int[] nums) {
        int val = nums[0];
        int nxtIdx = 1;
        int idx = 1;

        while(idx < nums.length) {
            int cur = nums[idx++];

            if(cur > val) {
                nums[nxtIdx++] = cur;
                val = cur;
            }
        }

        int count = 1;
        for(int i : nums) {
            if(i == val) break;
            count++;
        }
        
        return count;
    }
}