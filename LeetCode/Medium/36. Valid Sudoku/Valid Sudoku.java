class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> rows = new HashSet<>();

        for(int i = 0; i < board.length; i+=3) {
            for(int j = 0; j < board[0].length; j +=3) {
                if(!isValidSubBox(i, j, board)) return false;
            }
        }

        for(int i = 0; i < board.length; i++) {
            char cur = board[i][0];
            if(!rows.add(board[i][0]) || !isValidRow(i, board)) return false;

            rows.remove(cur);
        }

        rows = new HashSet<>();

        for(int i = 0; i < board[0].length; i++) {
            char cur = board[0][i];
            if(!isValidCol(i, board)) return false;

            rows.remove(cur);
        }

        return true;
    }

    boolean isValidCol(int c, char[][] board) {
        Set<Character> cols = new HashSet<>();

        for(int i = 0; i < board[0].length; i++) {
            if(board[i][c] == '.') continue;
            if(!cols.add(board[i][c])) return false;
        }

        return true;
    }


    boolean isValidRow(int r, char[][] board) {
        Set<Character> cols = new HashSet<>();

        for(int i = 0; i < board[0].length; i++) {
            if(board[r][i] == '.') continue;
            if(!cols.add(board[r][i])) return false;
        }

        return true;
    }

    boolean isValidSubBox(int r, int c, char[][] board) {
        Set<Character> sub = new HashSet<>();

        for(int i = r; i < r + 3; i++) {
            for(int j = c; j < c + 3; j++) {
                if(board[i][j] == '.') continue;
                if(!sub.add(board[i][j])) return false;
            }
        }

        return true;
    }
}