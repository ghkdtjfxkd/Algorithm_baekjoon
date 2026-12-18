class Solution {
    public int climbStairs(int n) {

        if(n == 1) return 1;
        int fib[] = new int[n + 1];

        fib[1] = 1;
        fib[2] = 2;
        for(int i = 3; i < fib.length; i++) {
            if(fib[i] == 0) {
                fib[i] = fib[i - 2] + fib[i - 1];
            }
        }

        return fib[n];
    }
}