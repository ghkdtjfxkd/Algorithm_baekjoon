class Solution {
    int nonZeroIdx = 0;
    public void moveZeroes(int[] nums) {
        nonZeroIdx = 0; // 호출마다 초기화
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
        for(int i = Math.max(nonZeroIdx + 1, startIdx); i < nums.length; i++) {
            if(nums[i] != 0) {
                nonZeroIdx = i;
                return nonZeroIdx;
            }
        }
        return -1;
    }
}