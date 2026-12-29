class Solution {
    public int reverse(int x) {
        String bit = String.valueOf(x);

        StringBuilder sb = new StringBuilder();    
        
        if(bit.startsWith("-")) {
            bit = bit.substring(1, bit.length());
            sb.append("-");
        }

        for(int i = bit.length() - 1; i >= 0; i--) {
            sb.append(bit.charAt(i));
        }

        int answer = 0;

        try {
            answer = Integer.parseInt(sb.toString());    
        } catch (NumberFormatException e) {
            answer = 0;
        }

        return answer;
    }
}