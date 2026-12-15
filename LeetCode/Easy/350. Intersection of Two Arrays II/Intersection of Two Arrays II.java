import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int len2 = nums2.length;

        List<Integer> ans = new ArrayList<>();

        if(len1 >= len2) {
            for(int i = 0; i < len2; i++) {
                int cur = nums2[i];
                for(int j = 0; j < len1; j++) {
                    if(nums1[j] == -1) continue;
                    if(cur == nums1[j]) {
                        ans.add(cur);
                        nums1[j] = -1;
                        break;
                    }
                }
            }
        } else {
            for(int i = 0; i < len1; i++) {
                int cur = nums1[i];
                for(int j = 0; j < len2; j++) {
                    if(nums2[j] == -1) continue;
                    if(cur == nums2[j]) {
                        ans.add(cur);
                        nums2[j] = -1;
                        break;
                    }
                }
            }
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}