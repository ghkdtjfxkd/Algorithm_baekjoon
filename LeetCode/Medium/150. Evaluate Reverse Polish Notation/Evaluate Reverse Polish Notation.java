import java.util.*;
class Solution {
    public int evalRPN(String[] tokens) {
        Map<String, BiFunction<Integer ,Integer, Integer>> opers = Map.of(
            "+", (a, b) -> a + b,
            "-", (a, b) -> a - b,
            "/", (a, b) -> a / b,
            "*", (a, b) -> a * b
        );

        Deque<Integer> st = new ArrayDeque<>();

        for(String t : tokens) {
            if(opers.containsKey(t)) {
                int after = st.pop();
                int before = st.pop();

                BiFunction<Integer, Integer, Integer> f = opers.get(t);
                st.push(f.apply(before, after));
            } else {
                st.push(Integer.parseInt(t));
            }
        }
        return st.pop();
    }
}