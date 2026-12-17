class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        Deque<int[]> q = new ArrayDeque<>();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(matrix[i][j] == 0) q.add(new int[] {i, j});
            }
        }

        while(!q.isEmpty()) {
            int[] cur = q.poll();
            int cr = cur[0];
            int cc = cur[1];

            for(int i = 0; i < n; i++) {
                if(matrix[i][cc] == 0) continue;
                matrix[i][cc] = 0;
            }

            for(int i = 0; i < m; i++) {
                if(matrix[cr][i] == 0) continue;
                matrix[cr][i] = 0;
            }
        }
    }
}