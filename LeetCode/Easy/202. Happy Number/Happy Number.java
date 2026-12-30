class Solution {
    public boolean isHappy(int n) {
        Set<Integer> nums = new HashSet<>();
        int cur = n;

        while(!nums.contains(cur)) {
            if(cur == 1) return true;

            nums.add(cur);
            cur = next(cur);
        }

        return false;
    }

    int next(int n) {
        int cur = n;
        int sum = 0;
        
        while(cur != 0) {
            int digit = cur % 10;
            cur /= 10;

            sum += (digit * digit);
        }
        return sum;
    }
}