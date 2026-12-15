import java.util.*;

class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> mp = Map.of(
            '(', ')',
            '{', '}',
            '[', ']'
        );

        Deque<Character> st = new ArrayDeque<>();
        for(char c : s.toCharArray()) {
            if(mp.keySet().contains(c)) {
                st.push(c);
                continue;
            }

            if(st.isEmpty() && mp.values().contains(c)) return false;
            if(mp.get(st.peek()) != c) return false;
            st.pop();
        }

        return st.isEmpty() ? true : false;
    }
}