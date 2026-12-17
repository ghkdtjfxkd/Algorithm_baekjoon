class Solution {
    public boolean isPowerOfThree(int n) {
        if(n == 1) return true;
        int cur = n;
        while(cur > 0) {
            if(cur % 3 != 0) return false;
            if(cur / 3 == 1) return true;
            cur /= 3;
        }
        return false;
    }
}