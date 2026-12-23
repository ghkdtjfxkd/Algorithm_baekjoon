import java.util.*;

class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> map = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000
        );
        
        int ans = 0;

        int ci = 0;
        int ni = 1;

        while(ci < s.length() -1) {
            int cur = map.get(s.charAt(ci));
            int nxt = map.get(s.charAt(ni));    

            if(cur < nxt) {
                ans += nxt - cur;
                ci++;
            } else {
                ans += cur;
            }
            ci++;
            ni = ci + 1;
        }

        if(ci != s.length()) {
            ans += map.get(s.charAt(ci));
        }
        
        return ans;
    }
}