class Solution {
    List<String> ans;
    public List<String> generateParenthesis(int n) {
        ans = new ArrayList<>();

        bt("(", 1, 0, n);
        return ans;
    }

    void bt(String cur, int l, int r, int n) {
        if(cur.length() == 2 * n) {
            ans.add(cur);
            return;
        }

        if(l < r) return;

        if(l < n) {
            bt(cur + "(", l + 1, r, n);
        }
        bt(cur + ")", l, r + 1, n); 
    }
}