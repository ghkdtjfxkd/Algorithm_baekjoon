import java.util.*;

class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> letters = new HashMap<>();

        for(char c : s.toCharArray()) letters.merge(c, 1, Integer::sum);

        for(char c : t.toCharArray()) {
            if(!letters.containsKey(c) || letters.get(c) == 0) return false;
            letters.replace(c, letters.get(c) - 1);
        }

        for(int count : letters.values()) {
            if(count != 0) return false;
        }
        return true;
    }
}