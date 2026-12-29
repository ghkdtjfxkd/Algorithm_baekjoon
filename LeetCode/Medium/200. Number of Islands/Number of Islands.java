import java.util.*;

class Solution {

    int[] dr = {-1, 0, 1, 0};
    int[] dc = {0, -1, 0, 1};
    
    int n;
    int m;
    public int numIslands(char[][] grid) {
        n = grid.length;
        m = grid[0].length; 
        boolean[][] visited = new boolean[n][m];
        int count = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(visited[i][j] || grid[i][j] == '0') continue;
                bfs(i, j, grid, visited);
                count++;
            }
        }

        return count;
    }

    void bfs(int row, int col, char[][] grid, boolean[][] visited) {
        Deque<int[]> q = new ArrayDeque<>();
        visited[row][col] = true;
        q.add(new int[] {row, col});

        while(!q.isEmpty()) {
            int[] cur = q.poll();

            int cr = cur[0];
            int cc = cur[1];

            for(int i = 0; i < 4; i++) {
                int nr = cr + dr[i];
                int nc = cc + dc[i];

                if(nr < 0 || nc < 0 || nr >= n || nc >= m) continue;
                if(visited[nr][nc] || grid[nr][nc] == '0') continue;
                visited[nr][nc] = true;
                q.add(new int[]{nr, nc});
            }
        }
    }
}