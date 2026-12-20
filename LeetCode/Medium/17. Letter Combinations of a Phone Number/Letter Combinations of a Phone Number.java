import java.util.*;
class Solution {
    Map<Character, char[]> map = Map.of(
            '2', new char[] {'a', 'b', 'c'},
            '3', new char[] {'d', 'e', 'f'},
            '4', new char[] {'g', 'h', 'i'},
            '5', new char[] {'j', 'k', 'l'},
            '6', new char[] {'m', 'n', 'o'},
            '7', new char[] {'p', 'q', 'r', 's'},
            '8', new char[] {'t', 'u', 'v'},
            '9', new char[] {'w', 'x', 'y', 'z'}
    );
    List<String> li = new ArrayList<>();
    public List<String> letterCombinations(String digits) {
        recursion(digits.length(), "", digits);
        return li;
    }

    void recursion(int left, String cur, String digits) {
        if(left == 0) {
            li.add(cur);
            return;
        }

        char[] cs = map.get(digits.charAt(digits.length() - left));

        for(int i = 0; i < cs.length; i++) {
            recursion(left - 1, cur + cs[i], digits);
        }
    }
}