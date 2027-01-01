class Solution {
    public int mySqrt(int x) {
        if(x == 0 || x == 1) return x;

        long start = 1;
        long end = (long) x + 1;

        while(start < end) {
            long mid = start + (end - start) / 2;

            long nxt = (mid) * (mid);

            if(nxt <= x) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }

        return (int) start - 1;
    }
}