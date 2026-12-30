class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();

        for(char c : s.toCharArray()) {
            if(Character.isLetter(c) || Character.isDigit(c)) {
                sb.append(c);
            }
        }

        String parsed = sb.toString().toLowerCase();
        System.out.println(parsed);
        for(int i = 0; i < parsed.length()/2; i++) {
            if(parsed.charAt(i) != parsed.charAt(parsed.length() - 1 - i)) return false;
        }


        return true;
    }
}