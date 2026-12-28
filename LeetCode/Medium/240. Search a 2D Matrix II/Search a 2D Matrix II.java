class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;

        for(int i = row - 1; i >= 0; i--) {
            if(matrix[i][0] <= target) {
                row = i + 1;
                break;
            }
        }

        for(int i = col - 1; i >= 0; i--) {
            if(matrix[0][i] <= target) {
                col = i + 1;
                break;
            }
        }

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                if(matrix[i][j] == target) return true;
            }
        }

        return false;
    }
}