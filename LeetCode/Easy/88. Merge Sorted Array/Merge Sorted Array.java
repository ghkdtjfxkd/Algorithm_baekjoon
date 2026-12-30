class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int idx = nums1.length - 1;
        int i1 = m - 1;
        int i2 = n - 1;

        while(i2 >= 0) {
            if(i1 < 0) {
                nums1[idx] = nums2[i2];
                i2--;
            } else if(nums2[i2] > nums1[i1]) {
                nums1[idx] = nums2[i2];
                i2--;
            } else {
                nums1[idx] = nums1[i1];
                i1--;
            }
            idx--;
        }
    }
}