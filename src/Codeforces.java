import java.io.*;
import java.util.*;

public class Codeforces {
    static class FastScanner {
        BufferedReader br;
        StringTokenizer st;

        FastScanner() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreTokens()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() { return Integer.parseInt(next()); }
        long nextLong() { return Long.parseLong(next()); }
    }

    public static void main(String[] args) {
        FastScanner fs = new FastScanner();
        StringBuilder out = new StringBuilder();

        int t = fs.nextInt();  // number of test cases

        while (t-- > 0) {
            solve(fs, out);
        }

        System.out.print(out);
    }

    static void solve(FastScanner fs, StringBuilder out) {
        // your logic per test case

        long n = fs.nextLong();
        long x1 = fs.nextLong();
        long x2 = fs.nextLong();
        long k = fs.nextLong();

        // n = 2 or 3
        if (n <= 3) {
            out.append(1).append('\n');
            return;
        }

        long diff = Math.abs(x1 - x2);
        long d = Math.min(diff, n - diff);

        out.append(d + k).append('\n');
    }
}