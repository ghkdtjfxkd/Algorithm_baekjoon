class Solution {
    List<String> ans;
    String[] letters = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        
    public List<String> letterCombinations(String digits) {
        ans = new ArrayList<>();
        bt("", 0, digits);
        return ans;
    }

    void bt (String cur, int idx, String digits) {
        if(idx == digits.length()) {
            ans.add(cur);
            return;
        }

        for(char c : letters[digits.charAt(idx) - '0'].toCharArray()) 
            bt(cur + c, idx + 1, digits);
    }
}