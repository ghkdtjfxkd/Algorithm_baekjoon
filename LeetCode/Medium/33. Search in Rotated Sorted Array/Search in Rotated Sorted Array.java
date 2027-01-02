class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        int rot = 0;

        while(l < r) {
            int mid = l + (r - l) / 2;

            if(nums[mid] > nums[nums.length - 1]) {
                rot = mid + 1;
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        int right = search(rot, nums.length -1, nums, target);


        if(target < nums[rot]) return -1;

        if(target > nums[nums.length - 1]) return search(0, rot, nums, target);

        return search(rot, nums.length -1, nums, target);
    }

    int search(int start, int end, int[] nums, int target) {
        int l = start;
        int r = end;
        int ans = -1;

        while(l <= r) {
            int mid = l + (r - l) / 2;
        //     if (nums[mid] >= target) {
        //         ans = mid;
        //         r = mid - 1;
        //     } else {
        //         l = mid + 1;
        //     }
        // }
        // return ans;
            if(nums[mid] == target) {
                return mid;   
            } else if(nums[mid] > target) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return ans;
    }
}