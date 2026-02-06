package DynamicProgramming;

import java.util.Arrays;

public class DP {
    static void climbingStair(int n){
        if(n == 0 || n == 1)  System.out.println( 1);
        // dp[i] is ith way to climb stair;
        int dp[] = new int[n+1];
        dp[0] = 1; dp[1] = 1;
        for(int i=2; i <=n;i++){
            dp[i] = dp[i-2] + dp[i-1];
            if(i == n) {
            System.out.println(dp[i]);
//                System.out.println(Arrays.toString(dp));
            };
        }
    }

    static int shortestCommonSupersequence(String a, String b){
        int m = a.length(), n = b.length();
        int[][] dp = new int[m+1][n+1];

        for(int i=0; i<m+1;i++)
            dp[i][0] = 0;
        for(int j=1; j<n+1;j++)
            dp[0][j] = 0;

        for(int i=1;i < m+1;i++){
            for(int j=1;j<n+1;j++){
                if(a.charAt(i-1) == b.charAt(j-1))
                    dp[i][j] = 1+ dp[i-1][j-1];
                else
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
            }
        }
        return m+n - dp[m][n];
    }
    public static void main(String[] args) {
//        climbingStair(5);
        System.out.println(
            shortestCommonSupersequence("aggtab","gxtxayb")
        );
    }
}
