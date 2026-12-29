import java.util.*;

class Solution {
    public int evalRPN(String[] tokens) {
        Map<String, BinaryOperator<Integer>> map = Map.of(
            "+", (a, b) -> a + b,
            "-", (a, b) -> a - b,
            "*", (a, b) -> a * b,
            "/", (a, b) -> a / b
        );

        int ans = 0;
        Deque<Integer> st = new ArrayDeque<>();

        for(String s : tokens) {
            if(!map.containsKey(s)) {
                st.push(Integer.parseInt(s));
            } else {
                int second = st.pop();
                int first = st.pop();

                st.push(map.get(s).apply(first, second));
            }
        }

        return st.pop();
    }
}