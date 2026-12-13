class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0; i < 9; i++) {
            if(hasDuplicateInRow(i, board) || hasDuplicateInCol(i, board)) return false;
        }

        for(int i = 0; i < 9; i += 3) {
            for(int j = 0; j < 9; j += 3) {
                if(hasDuplicateInBox(i, j, board)) return false;
            }
        }
        return true;
    }

    boolean hasDuplicateInBox(int row, int col, char[][] board) {
        boolean[] exists = new boolean[10];
        for(int i = row; i < row + 3; i++) {
            for(int j = col; j < col + 3; j++) {
                if(board[i][j] == '.') continue;

                if(exists[board[i][j] - '0']) return true;
                exists[board[i][j] - '0'] = true;
            }
        }
        return false;
    }

    // 행 하나를 좌우로
    boolean hasDuplicateInRow(int row, char[][] board) {
        boolean[] exists = new boolean[10];
        for(int i = 0; i < 9; i++) {
            if(board[row][i] == '.') continue;

            if(exists[board[row][i] - '0']) return true;
            exists[board[row][i] - '0'] = true;
        }
        return false;
    }

    // 열 하나를 위아래로
    boolean hasDuplicateInCol(int col, char[][] board) {
        boolean[] exists = new boolean[10];
        for(int i = 0; i < 9; i++) {
            if(board[i][col] == '.') continue;

            if(exists[board[i][col] - '0']) return true;
            exists[board[i][col] - '0'] = true;
        }
        return false;
    }
}