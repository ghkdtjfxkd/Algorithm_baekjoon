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
        int idx = -1;
        for(int i = 0; i < s.length() - 1; i++) {
            int cur = map.get(s.charAt(i));
            int nxt = map.get(s.charAt(i + 1));

            if(cur >= nxt) ans += cur;
            else {
                ans += nxt - cur;
                idx = i + 1;
                i++;
            }
        }
        
        return idx == s.length() - 1 ? ans : ans + map.get(s.charAt(s.length() - 1));
    }
}