class Solution {
    public int uniquePaths(int m, int n) {
        int total = m + n - 2;
                 
        int down = Math.min(m, n) - 1;   
        long ans = 1;

        for (int i = 1; i <= down; i++) {
            ans = ans * (total - down + i) / i;
        }

        return (int) ans;
    }
}