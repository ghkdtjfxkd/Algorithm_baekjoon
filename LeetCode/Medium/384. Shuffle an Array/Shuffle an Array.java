class Solution {
    int[] origin;
    int[] suff;

    public Solution(int[] nums) {
        origin = nums;
        suff = new int[origin.length];

        for(int i = 0; i < origin.length; i++) suff[i] = origin[i]; 
    }
    
    public int[] reset() {
        return origin;
    }
    
    public int[] shuffle() {
        Random rand = new Random();
        for(int i = 0; i < origin.length; i++) {
            int pick = rand.nextInt(i, origin.length);

            int tmp = suff[i];
            suff[i] = suff[pick];
            suff[pick] = tmp;
        }

        return suff;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */