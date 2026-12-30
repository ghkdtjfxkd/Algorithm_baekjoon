class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int len2 = nums2.length;
        
        List<Integer> duplicates = new ArrayList<>();
        if(len1 < len2) {
            makeList(nums1, nums2, duplicates);
        } else {
            makeList(nums2, nums1, duplicates);
        }

        return duplicates.stream().mapToInt(Integer::intValue).toArray();
    }

    void makeList(int[] small, int[] large, List<Integer> duplicates) {
        for(int i = 0; i < small.length; i++) {
            for(int j = 0; j < large.length; j++) {
                if(large[j] == -1) continue;
                if(large[j] == small[i]) {
                    duplicates.add(large[j]);
                    small[i] = -1;
                    large[j] = -1;
                }
            }
        }
    }
}