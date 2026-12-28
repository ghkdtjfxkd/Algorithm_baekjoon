class Solution {
    public void moveZeroes(int[] nums) {
        int nxtIdx = nextZeroIdx(0, nums);
        int idx = 0;

        while(idx < nums.length) {
            int cur = nums[idx];

            if(cur != 0) {
                if(nxtIdx < idx && nxtIdx > -1) {
                    int tmp = cur;
                    nums[idx] = 0;
                    nums[nxtIdx] = cur;
                    nxtIdx = nextZeroIdx(nxtIdx + 1, nums);
                }
            }

            idx++;
        }
    }

    int nextZeroIdx(int start, int[] nums) {
        int idx = start;
        while(idx < nums.length) {
            if(nums[idx] == 0) {
                return idx;
            }
            idx++;
        }
        return -1;
    }
}