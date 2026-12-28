import java.util.*;

class Solution {
    public void setZeroes(int[][] matrix) {
        
        boolean firstRowIsZero = false;
        boolean firstColIsZero = false;

        for(int i = 0; i < matrix[0].length; i++) {
            if(matrix[0][i] == 0) {
                firstRowIsZero = true;
                break;
            }
        }

        for(int i = 0; i < matrix.length; i++) {
            if(matrix[i][0] == 0) {
                firstColIsZero = true;
                break;
            }
        }

        for(int i = 1; i < matrix.length; i++) {
            for(int j = 1; j < matrix[0].length; j++) {
                if(matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        for(int i = 1; i < matrix.length; i++) {
            if(matrix[i][0] != 0) continue;
            Arrays.fill(matrix[i], 0);
        }

        for(int i = 1; i < matrix[0].length; i++) {
            if(matrix[0][i] != 0) continue;

            for(int j = 0; j < matrix.length; j++ ) {
                matrix[j][i] = 0;
            }
        }

        if(firstColIsZero) {
            for(int i = 0; i < matrix.length; i++) {
                matrix[i][0] = 0;
            }
        }

        if(firstRowIsZero) {
            Arrays.fill(matrix[0], 0);
        }

    }
}