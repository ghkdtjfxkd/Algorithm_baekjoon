import java.util.*;
class Solution {
    public int[] plusOne(int[] digits) {
        int[] ans = new int[digits.length + 1];

        int prev = digits[digits.length - 1] + 1;

        if(prev >= 10) {
            ans[digits.length] = prev - 10;
            ans[digits.length - 1] += 1;
        } else {
            ans[digits.length] = prev;
        }

        for(int i = digits.length - 1; i > 0; i--) {
            int cur = digits[i - 1] + ans[i];

            if(cur >= 10) {
                ans[i] = cur - 10;
                ans[i - 1] += 1;
            } else {
                ans[i] = cur;
            }
        }

        if(ans[0] == 0) {
            return Arrays.copyOfRange(ans, 1, ans.length);
        }
        return ans;
    }
}