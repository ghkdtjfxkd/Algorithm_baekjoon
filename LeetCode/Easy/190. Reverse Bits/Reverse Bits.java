class Solution {
    public int reverseBits(int n) {
        String bi = Integer.toString(n, 2);
        int addedZero = 32 - bi.length();
        String zeros = "0".repeat(addedZero);

        StringBuilder sb = new StringBuilder();
        System.out.println(bi.length());
        bi = sb.append(bi).reverse().append(zeros).toString();
      
        return Integer.parseInt(bi, 2);
    }
}