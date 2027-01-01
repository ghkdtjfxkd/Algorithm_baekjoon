class Solution {
    public int myAtoi(String s) {
        s = s.strip();

        if(s.length() == 0) return 0;
        
        char head = s.charAt(0);
        int start = 0;
        boolean isNegative = false;
        if(!Character.isDigit(head)) {
            if(head != '+' && head != '-') return 0;
            start = 1;
            if(head == '-') isNegative = true;
        }

        int ans = 0;

        if(isNegative) {
            for(int i = start; i < s.length(); i++) {
                char cur = s.charAt(i);
                if(!Character.isDigit(cur)) break;
                if(ans > (Integer.MAX_VALUE - (cur - '0')) / 10) return Integer.MIN_VALUE;
                ans = ans * 10 + cur - '0'; 
            }
            return ans * - 1;
        } else { 
            for(int i = start; i < s.length(); i++) {
                char cur = s.charAt(i);
                if(!Character.isDigit(cur)) break;
                if(ans > (Integer.MAX_VALUE - (cur - '0')) / 10) return Integer.MAX_VALUE;
             
                ans = ans * 10 + cur - '0';
            }
            return ans;
        }
    }
}