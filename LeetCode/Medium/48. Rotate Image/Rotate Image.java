import java.util.*;

class Solution {
    public void rotate(int[][] matrix) {
        upsideDown(matrix);
        diagonally(matrix);
    }

    public void upsideDown(int[][] matrix) {
        int mid = matrix.length / 2;
        for(int i = 0; i < mid; i ++) {
            for(int j = 0; j < matrix[0].length; j++) {
                int tmp = matrix[i][j];
                matrix[i][j] = matrix[matrix.length - 1 - i][j];
                matrix[matrix.length - 1- i][j] = tmp;
            }
        }
    }

    public void diagonally(int[][] matrix) {
        for(int i = 0; i < matrix.length - 1; i++) {
            for(int j = i + 1; j < matrix[0].length; j++) {
                int tmp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = tmp;
            }
        }
    }
}