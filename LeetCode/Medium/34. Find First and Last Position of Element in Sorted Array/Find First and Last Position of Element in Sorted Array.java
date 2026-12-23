class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] idcs = new int[2];

        int l = 0;
        int r = nums.length;

        while(l < r) {
            int mid = l + (r - l) / 2;
            
            if(nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        idcs[0] = l;

        l = -1;
        r = nums.length - 1;

        while(l < r) {
            int mid = l + (r - l + 1) / 2; 

            if(nums[mid] > target) {
                r = mid - 1;
            } else {
                l = mid;
            }
        }
    
        idcs[1] = r;


        if(idcs[0] > idcs[1]) {
            return new int[] {-1, -1};
        }
        return idcs;
    }
}