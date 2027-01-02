class Solution {
    public int reverse(int x) {
        String s = String.valueOf(x);

        int sign = 1;
        int start = 0;
        if(x < 0) {
            sign = -1;
            start = 1;
            s = s.substring(1, s.length());
        }

        StringBuilder sb = new StringBuilder();
        sb.append(s);
        sb.reverse();

        s = sb.toString();

        int ans = 0;
        for(int i = 0; i < s.length(); i++) {
            int cur = (s.charAt(i) - '0') * sign;
            if(ans + cur> Integer.MAX_VALUE / 10 + cur) return 0;
            
            if(ans + cur < Integer.MIN_VALUE / 10 + cur) return 0;
            ans = ans * 10 + cur; 
        }
        return ans;
    }
}