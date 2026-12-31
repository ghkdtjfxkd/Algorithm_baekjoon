class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.isEmpty()) return 0;
        Set<Character> vals = new HashSet<>();

        int l = 0;
        int r = 1;

        vals.add(s.charAt(l));

        int max = 1;
        while(r < s.length()) {
            if(!vals.contains(s.charAt(r))) {
                vals.add(s.charAt(r));
                max = Math.max(max, vals.size());
                r++;
            } else {
                vals.remove(s.charAt(l));
                l++;
            }
        }

        return max;
    }
}