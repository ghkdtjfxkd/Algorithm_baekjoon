class Solution {
    public String longestCommonPrefix(String[] strs) {
        String ans = "";

        int sLen = 200;

        for(String s : strs) sLen = Math.min(s.length(), sLen);

        for(int i = 0; i < sLen; i++) {
            char cur = strs[0].charAt(i);

            boolean isCommon = true;
            for(int j = 1; j < strs.length; j++) {
                if(strs[j].charAt(i) != cur) {
                    isCommon = false;
                    break;
                } 
            }

            if(isCommon) {
                ans += cur;
            } else {
                break;
            }
        }
        return ans;
    }
}