class Solution {

    int target;
    public String countAndSay(int n) {
        target = n;
        return parse(1, "1");
    }

    String parse(int n, String cur) {
        if(n == target) {
            return cur;
        }

        char pre = cur.charAt(0);
        int same = 1;
        String val = "";
        
        for(int i = 1; i < cur.length(); i++) {
            char c = cur.charAt(i);

            if(c == pre) {
                same++;
            } else {
                val = val + String.valueOf(same) + pre;
                pre = c;
                same = 1;
            }
        }
        val = val + String.valueOf(same) + pre;
        return parse(n + 1, val);
    }
}