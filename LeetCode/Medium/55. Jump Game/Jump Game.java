class Solution {

    boolean[] visited;
    public boolean canJump(int[] nums) {
        if(nums.length == 1) return true;
        visited = new boolean[nums.length];
        visited[0] = true;

        for(int i = 0; i < nums[0]; i++) {
            visited[i] = true;
            if(isReachable(i, nums)) return true;
        }

        return false;
    }

    boolean isReachable(int cur, int[] nums) {
        if(cur + nums[cur] >= nums.length - 1) return true;

        for(int i = cur + 1; i <= cur + nums[cur]; i++) {
            if(visited[i]) continue;
            visited[i] = true;
            if(isReachable(i, nums)) return true;
        }
        
        return false;
    }
}