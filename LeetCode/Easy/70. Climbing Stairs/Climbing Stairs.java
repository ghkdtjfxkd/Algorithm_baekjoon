class Solution {
    public int climbStairs(int n) {
        if(n < 3) return n;

        int first = 1;
        int second = 2;
        int cur = 0;
        for(int i = 3; i <= n; i++) {
            cur = first + second;
            first = second;
            second = cur;
        }

        return cur;
    }
}