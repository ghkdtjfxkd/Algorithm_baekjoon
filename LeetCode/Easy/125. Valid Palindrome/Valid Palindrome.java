class Solution {
    public boolean isPalindrome(String s) {
        String lowercase = s.toLowerCase();
        StringBuilder sb = new StringBuilder();

        for(char c : lowercase.toCharArray()) {
            if(!Character.isLetterOrDigit(c)) continue;
            sb.append(c);
        }

        String straight = sb.toString();
        String reverse = sb.reverse().toString();
        
        return straight.equals(reverse);
    }
}