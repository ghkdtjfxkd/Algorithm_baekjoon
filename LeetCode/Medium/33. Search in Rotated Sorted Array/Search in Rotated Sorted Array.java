class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        
        while(l < r) {
            int mid = l + (r - l) / 2;

            if(nums[mid] > nums[r]) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        int start = l; 
        if(target == nums[start]) return start;

        if(target <= nums[nums.length -1]) {

            l = start;
            r = nums.length - 1;
            
            int ans = -1;
            while(l <= r) {
                int mid = l + (r - l) / 2;

                if(nums[mid] == target) {
                    return mid;
                } 

                if(nums[mid] > target) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
            return ans;

        } else {
            
            l = 0;
            r = start;

            int ans = -1;
            while(l <= r) {
                int mid = l + (r - l) / 2;

                if(nums[mid] == target) {
                    return mid;
                } 

                if(nums[mid] > target) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
            return ans;
        }
    }
}