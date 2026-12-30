class Solution {
    public String countAndSay(int n) {
        String s = "1";
        int left = n;
        
        while(left > 1) {
            int count = 1;
            char prev = s.charAt(0);

            StringBuilder sb = new StringBuilder();

            for(int i = 1; i < s.length(); i++) {
                char cur = s.charAt(i);

                if(cur != prev) {
                    sb.append(count);
                    sb.append(prev);

                    prev = cur;
                    count = 1;
                } else {
                    count++;
                }

            }
            sb.append(count);
            sb.append(prev);
            
            s = sb.toString();   
            left--;
        }
        return s;
    }
}