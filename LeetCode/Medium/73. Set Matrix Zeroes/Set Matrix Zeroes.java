class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        Set<Integer> rs = new HashSet<>();
        Set<Integer> cs = new HashSet<>();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(matrix[i][j] == 0) {
                    rs.add(i);
                    cs.add(j);
                }
            }
        }

        for(int r : rs) {
            for(int i = 0; i < m; i++) {
                matrix[r][i] = 0;
            }
        }

        for(int c : cs) {
            for(int i = 0; i < n; i++) {
                matrix[i][c] = 0;
            }
        }
    }
}