class Solution {
    public int reverse(int x) {
        String bitX = Integer.toString(x);        
        boolean minus = false;
        
        if(bitX.charAt(0) == '-') {
            bitX = bitX.substring(1);
            minus = true;
        }

        StringBuilder sb = new StringBuilder();
        String rev = sb.append(bitX).reverse().toString();

        int revInt = 0;
        for(char c : rev.toCharArray()) {
            int digit = c - '0';

            if(revInt > Integer.MAX_VALUE / 10) return 0;
            if(revInt == Integer.MAX_VALUE / 10 && digit > 7) return 0;
            revInt = 10 * revInt + digit;
        }
        

        return minus ? revInt * -1 : revInt;
    }
}