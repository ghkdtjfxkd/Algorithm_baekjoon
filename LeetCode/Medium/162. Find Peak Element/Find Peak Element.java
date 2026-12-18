class Solution {
    public int findPeakElement(int[] nums) {
        int start = 0;
        int end = nums.length -1;
    
        while (start < end) {
            int mid = (start + end) / 2; 
            int right = nums[mid + 1];

            if(nums[mid] > right) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }
}