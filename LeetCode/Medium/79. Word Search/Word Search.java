class Solution {
    int n;
    int m;
    int[] dr = {-1, 0, 1, 0};
    int[] dc = {0, -1, 0, 1};
    public boolean exist(char[][] board, String word) {
        n = board.length;
        m = board[0].length;

        boolean[][] visited = new boolean[n][m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(board[i][j] != word.charAt(0)) continue;
                visited[i][j] = true;
                if(dfs(i, j, board, visited, "" + board[i][j], word)) return true;
                visited[i][j] = false;
            }
        }
        return false;
    }

    boolean dfs(int r, int c, char[][] board, boolean[][] visited, String cur, String word) {
        if(cur.length() == word.length()) {
            return cur.equals(word);
        }
        char ch = word.charAt(cur.length());
        for(int i = 0; i < 4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];
            if(nr < 0 || nc < 0 || nr >= n || nc >= m) continue;
            if(visited[nr][nc] || board[nr][nc] != ch) continue;
            visited[nr][nc] = true;
            if(dfs(nr, nc, board, visited, cur + ch, word)) {
                return true;
            }
            visited[nr][nc] = false;
        }
        return false;
    }
}