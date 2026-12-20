import java.util.*;

class Solution {
    public boolean isHappy(int n) {
        int next = n;
        Set<Integer> set = new HashSet<>();
        
        while(next != 1) {
            if(!set.add(next)) return false;
            char[] arr = String.valueOf(next).toCharArray();
            int cur = 0;
            for(char c : arr) {
                cur += (c - '0') * (c - '0');
            }
            next = cur;
        }
        return true;
    }
}