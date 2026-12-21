class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];

        int maxSum = nums[0];
        int prevSum = nums[0];

        for(int i = 1; i < n; i++) {
            int cur = nums[i];

            if(prevSum + cur < cur) {
                prevSum = cur;
            } else {
                prevSum += cur;
            }

            maxSum = Math.max(prevSum, maxSum);
        }

        return maxSum;
    }
}