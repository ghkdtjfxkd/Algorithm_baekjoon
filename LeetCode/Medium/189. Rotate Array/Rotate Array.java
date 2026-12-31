class Solution {
    public void rotate(int[] nums, int k) {
        int len = nums.length - 1;
        k %= nums.length;
        reverse(0, len, nums);
        reverse(0, k - 1, nums);
        reverse(k, len, nums);
    }

    void reverse(int start, int end, int[] nums) {
        while(start < end) {
            int tmp = nums[start];
            nums[start] = nums[end];
            nums[end] = tmp;
            start++;
            end--;
        }
    }
}