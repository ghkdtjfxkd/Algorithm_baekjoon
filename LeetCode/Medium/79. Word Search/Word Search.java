import java.util.*;
class Solution {
    int n;
    int m;
    int len;
    String target;
    int[] dr = {-1, 0, 1, 0};
    int[] dc = {0, -1, 0, 1};
    public boolean exist(char[][] board, String word) {
        
        n = board.length;
        m = board[0].length;
        len = word.length();
        target = word;

        boolean[][] visited = new boolean[n][m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(board[i][j] == word.charAt(0)) {
                    visited[i][j] = true;
                    if(dfs(i, j, "" + board[i][j], board, visited)) return true;
                    visited[i][j] = false; 
                }
            }
        }
        return false;
    }

    boolean dfs(int r, int c, String cur, char[][]board, boolean[][] visited) {
        if(cur.length() == len) {
            return target.equals(cur);
        }

        int nIdx = cur.length();
        for(int i = 0; i < 4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];

            if(nr < 0 || nc < 0 || nr >= n || nc >= m) continue;
            if(visited[nr][nc] || target.charAt(nIdx) != board[nr][nc]) continue;
            visited[nr][nc] = true;
            if(dfs(nr, nc, cur + board[nr][nc], board, visited)) return true;
            visited[nr][nc] = false;
        }
        return false;
    }
}