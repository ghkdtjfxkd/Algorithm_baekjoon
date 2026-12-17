class Solution {
    public void moveZeroes(int[] nums) {
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0) {
                int nextNonZeroIdx = findFirstOfNonZeroIndex(nums, i + 1);
                if(nextNonZeroIdx == -1) return;

                nums[i] = nums[nextNonZeroIdx];
                nums[nextNonZeroIdx] = 0;
            }
        }
    }

    int findFirstOfNonZeroIndex(int[] nums, int startIdx) {
        for(int i = startIdx; i < nums.length; i++) {
            if(nums[i] != 0) return i;
        }
        return -1;
    }
}