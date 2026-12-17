import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = 0;

        for(int i = 0; i < s.length(); i++) {
            if(s.length() - i < len) break;
            
            Set<Character> cs = new HashSet<>();

            for(int j = i; j < s.length(); j++) {
                if(!cs.add(s.charAt(j))) {
                    break;
                }
            }

            if(cs.size() > len) {
                len = cs.size();
            }
        }
        return len;
    }
}