class Solution {
    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        
        while(start < end) {
            int mid = (start + end) / 2;

            if(nums[mid] > nums[end]) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        int rotateStart = start;
    
        int ans = binarySearch(rotateStart, nums.length - 1, nums, target);
        return ans != -1 ? ans : binarySearch(0, rotateStart - 1, nums, target);
    }

    int binarySearch(int s, int e, int[] nums, int target) {
        int start = s;
        int end = e;

        while(start < end) {
            int mid = (start + end) / 2;

            if(nums[mid] == target) {
                return mid;
            } else if(nums[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return nums[start] == target ? start : -1;
    }
}