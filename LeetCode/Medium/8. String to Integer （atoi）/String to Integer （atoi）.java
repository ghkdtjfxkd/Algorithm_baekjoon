class Solution {
    public int myAtoi(String s) {
        int idx = 0;
        boolean wasSignAppeared = false;
        boolean wasNumberAppeared = false;

        s = s.strip();
        long ans = 0;
        long sign = 1;
        while(idx < s.length()) {
            char cur = s.charAt(idx++);
            if(!Character.isDigit(cur)) {
                if(!wasSignAppeared && !wasNumberAppeared) {
                    if(cur == '-' || cur == '+') {
                        wasSignAppeared = true;

                        if(cur == '-') {
                            sign = -1;
                        }
                        continue;
                    }
                } 
                break; 
            } else {
                wasNumberAppeared = true;
                ans = ans * 10 + (cur - '0');

                if(ans > Integer.MAX_VALUE) break; 
            }
        }

        if(ans * sign < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        if(ans * sign > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        return (int) (ans * sign);
    }
}