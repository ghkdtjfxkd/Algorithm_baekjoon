class Solution {
    public int climbStairs(int n) {
        int fib[] = new int[n + 1];
        if(n < 3) return n;
    
        fib[1] = 1;
        fib[2] = 2;

        for(int i = 3; i <= n; i++) {
            fib[i] = fib[i - 2] + fib[i - 1];
        }
        return fib[n];
    }
}