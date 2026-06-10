package Practice.codeforce;

import java.io.*;
import java.util.*;

public class Main {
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

        int n = fs.nextInt();
        int left = 1;
        int right = 3 * n;

        for (int i = 0; i < n; i++) {
            int small = left++;
            int large = right--;
            int secondLarge = right--;

            out.append(small).append(" ")
                    .append(large).append(" ")
                    .append(secondLarge).append(" ");
        }
        out.append("\n");
    }

}