class Solution {
    public int majorityElement(int[] nums) {
        
        int cnt = 0;
        int cur = 0;
        for(int i : nums) {
            if(cnt == 0) cur = i;

            if(cur == i) cnt++;
            else cnt--;
        }

        return cur;
    }
}