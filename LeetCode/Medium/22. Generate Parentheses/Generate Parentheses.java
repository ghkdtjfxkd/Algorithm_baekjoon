import java.util.*;

class Solution {
    List<String> set = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        backtracking("(", 1, 0, n);
        return set;
    }

    void backtracking(String cur, int left, int right, int n) {
        if(cur.length() == 2 * n) {
            if(left == right) {
                set.add(cur);
            }
            return;
        }

        if(left < right || left > n) return;

        backtracking(cur + ")", left, right + 1, n);
        backtracking(cur + "(", left + 1, right, n);
    }
}