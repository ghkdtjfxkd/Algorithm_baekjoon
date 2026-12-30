class Solution {
    public int strStr(String haystack, String needle) {
        for(int i = 0; i < haystack.length() - needle.length() + 1; i++) {
            boolean isCorrect = true;
            for(int j = 0; j < needle.length(); j++) {
                if(haystack.charAt(i + j) != needle.charAt(j)) {
                    isCorrect = false;
                    break;
                }
            }

            if(isCorrect) {
                return i;
            }
        }

        return -1;
    }
}