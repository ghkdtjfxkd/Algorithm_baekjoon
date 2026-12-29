import java.util.*;

class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> map = Map.of(
            '(', ')',
            '[', ']',
            '{', '}'
        );

        Deque<Character> st = new ArrayDeque<>();

        for(char c : s.toCharArray()) {
            if(map.containsKey(c)) {
                st.push(c);
            } else {
                if(st.isEmpty() || map.get(st.peek()) != c) return false;
                st.pop();
            }
        }
        return st.isEmpty();
    }
}