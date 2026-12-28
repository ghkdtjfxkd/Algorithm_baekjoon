import java.util.*;

class Solution {
    public void sortColors(int[] nums) {
        int nxt = nextColorIdx(0, nums, 0);
        int idx = 0;

        System.out.println(nxt);

        while(idx < nums.length) {
            if(nxt == -1) break;
            int cur = nums[idx];

            if(cur != 0) {
                int tmp = nums[nxt];

                nums[nxt] = cur;
                nums[idx] = tmp;
            }
            nxt = nextColorIdx(idx + 1, nums, 0);
            idx++;
        }

        nxt = nextColorIdx(0, nums, 1);        
        while(idx < nums.length) {
            if(nxt == -1) break;

            int cur = nums[idx];

            if(cur != 1 && cur != 0) {
                int tmp = nums[nxt];
                nums[nxt] = cur;
                nums[idx] = tmp;
            }
            nxt = nextColorIdx(idx + 1, nums, 1);
            idx++;
        }

    }

    int nextColorIdx(int start, int[] nums, int color) {
        int idx = start;
        while(idx < nums.length) {
            if(nums[idx] == color) return idx;
            idx++;
        }
        return -1;
    }
}