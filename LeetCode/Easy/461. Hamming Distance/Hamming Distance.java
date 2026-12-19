class Solution {
    public int hammingDistance(int x, int y) {
        String xb = String.format("%32s", Integer.toString(x, 2)).replace(" ", "0");
        String yb = String.format("%32s", Integer.toString(y, 2)).replace(" ", "0");

        int count = 0;

        for(int i = 0; i < 32; i++) {
            count += xb.charAt(i) ^ yb.charAt(i);
        }

        return count;
    }
}