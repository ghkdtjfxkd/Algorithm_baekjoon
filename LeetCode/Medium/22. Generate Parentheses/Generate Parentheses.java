import java.util.*;

class Solution {
    Set<String> set = new HashSet<>();

    public List<String> generateParenthesis(int n) {
        backtracking("(", 1, 0, n);
        return set.stream().toList();
    }

    void backtracking(String cur, int left, int right, int n) {
        if(cur.length() == 2 * n) {
            if(left == right && cur.endsWith(")")) {
                set.add(cur);
            }
            return;
        }

        if(left < right) return;

        backtracking(cur + ")", left, right + 1, n);
        backtracking(cur + "(", left + 1, right, n);
    }
}