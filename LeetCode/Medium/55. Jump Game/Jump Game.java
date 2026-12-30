class Solution {
    public boolean canJump(int[] nums) {
        boolean[] reach = new boolean[nums.length];
        reach[0] = true;

        for(int i = 0; i < nums.length - 1; i++) {
            if(!reach[i]) return false;
            
            int next = i + nums[i];

            if(next >= nums.length - 1) return true;

            for(int j = i + 1; j <= next; j++) {
                reach[j] = true;
            }
        }

        return reach[nums.length - 1];
    }
}