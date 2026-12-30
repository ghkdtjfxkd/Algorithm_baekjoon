class Solution {
    public String longestCommonPrefix(String[] strs) {
        int min = 200;

        for(String s : strs) min = Math.min(min, s.length());

        String ans = strs[0];
        for(int i = 0; i <= min; i++) {
            ans = strs[0].substring(0, i);
            for(String s : strs) {
                if(!ans.equals(s.substring(0, i))) return strs[0].substring(0, i - 1);
            }
        }
        return ans;
    }
}