import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    static int[] dr = {1, 0, 1};
    static int[] dc = {0, 1, 1};

    static int n;
    static int m;
    static int[][] maze;
    static int[][] memo;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stt = new StringTokenizer(br.readLine());

        n = Integer.parseInt(stt.nextToken());
        m = Integer.parseInt(stt.nextToken());
        maze = new int[n + 1][m + 1];

        for(int i = 1; i <=n; i++) {
            stt = new StringTokenizer(br.readLine());
            for (int j = 1; j <= m; j++) {
                maze[i][j] = Integer.parseInt(stt.nextToken());
            }
        }
        memo = new int[n + 1][m + 1];
        search();
        System.out.println(memo[n][m]);
    }

    static void search() {
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= m; c++) {
                int best = 0;
                for (int i = 0; i < dr.length; i++) {
                    int pr = r - dr[i];
                    int pc = c - dc[i];
                    best = Math.max(best, memo[pr][pc]);
                }
                memo[r][c] = best + maze[r][c];
            }
        }
    }
}
