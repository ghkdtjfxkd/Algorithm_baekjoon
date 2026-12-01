import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < t; i++) {
            StringTokenizer stt = new StringTokenizer(br.readLine());
            sb.append(lcm(Integer.parseInt(stt.nextToken()), Integer.parseInt(stt.nextToken()))).append('\n');
        }
        System.out.print(sb);
    }
    static int lcm(int a, int b) { return a / gcd(a, b) * b; }
    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b);}
}
