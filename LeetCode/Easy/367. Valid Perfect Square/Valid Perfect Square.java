class Solution {
    public boolean isPerfectSquare(int num) {
        if(num == 1) return true;

        long l = 0;
        long r = num;

        while(l < r) {
            long mid = l + (r - l) / 2;

            long sq = mid * mid;

            if(num == sq) {
                return true;
            } else if(sq > num) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        return false;
    }
}