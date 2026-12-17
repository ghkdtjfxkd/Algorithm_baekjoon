class Solution {
    int start = 0;
    public void sortColors(int[] nums) {
        int red = 0;
        int white = 0;
        int blue = 0;

        for(int i : nums) {
            if(i == 0) {
                red++;
            } else if(i == 1) {
                white++;
            } else {
                blue++;
            }
        }

        fillColors(red, nums, 0);
        fillColors(white, nums, 1);
        fillColors(blue, nums, 2);
    }

    void fillColors(int count, int[] nums, int color) {
        for(int i = start; i < start + count; i++) {
            nums[i] = color;
        }

        start = start + count;
    }
}