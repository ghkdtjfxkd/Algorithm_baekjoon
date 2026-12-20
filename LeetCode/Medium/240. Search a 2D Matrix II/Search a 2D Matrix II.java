class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int endCol = m - 1;
        for(int i = m - 1; i >= 0; i--) {
            if(matrix[0][i] <= target) {
                endCol = i;
                break;
            }
        }

        int endRow = n - 1;
        for(int i = n - 1; i >= 0; i--) {
            if(matrix[i][0] <= target) {
                endRow = i;
                break;
            }
        }
        
        for(int i = 0; i <= endRow; i++) {
            for(int j = 0; j <= endCol; j++) {
                if(matrix[i][j] == target) return true;
            }
        }

        return false;
    }
}