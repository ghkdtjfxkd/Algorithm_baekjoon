import java.util.*;

class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> letters = new LinkedHashMap<>();

        for(char c : s.toCharArray()) letters.merge(c, 1, Integer::sum);
    
        for(int i = 0; i < s.length(); i++) {
            if(letters.get(s.charAt(i)) == 1) return i; 
        }
        return -1;
    }
}