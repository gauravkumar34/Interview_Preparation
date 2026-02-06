package DynamicProgramming;

import java.util.Arrays;

public class FibonacciSeries {
//    recursive code tc = O (2^n) sc = O(n)
    int fibonacci(int n){
        // base case
        if(n == 0 || n == 1)
            return 1;
        return fibonacci(n-1) + fibonacci(n-2);
    }

//     memoization  tc = O (n) sc = O(n)
    int fibonacci(int n, int[] dp){
        if(n == 0 || n==1)
            return 1;
        if(dp[n] != -1){
            return dp[n];
        }
        return dp[n] = fibonacci(n-1,dp) + fibonacci(n-2,dp);
    }

//   Top-down / Tabular Approach (REAL DP)  tc = O (n) sc = O(n)
    int fibonacciDP(int n){
        if(n == 0 || n == 1)
            return 1;
//        dp[i] will be the value of fibonacci at ith positions
        int[] dp = new int[n+1];
//        prefilled the expected base case
        dp[0] = 1; dp[1] = 1;
//        now from n=2 iterate through the till equal n (i == n);
        for(int i = 2; i <=n;i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }

//      Space Optimized DP  tc = O (n) sc = 1
    int fibonacciDPSpaceOp(int n){
        if(n == 0 || n== 1)
            return 1;
        int pp = 1 , p=1, curr=0;
        for(int i=2; i <=n;i++){
            curr  = pp + p;
            pp = p;
            p = curr;
        }
        return curr;
    }
    public static void main(String[] args) {
        FibonacciSeries series = new FibonacciSeries();
        int n = 5;
//        int result = series.fibonacci(n);
//        int[] meme = new int[n+1];
//        Arrays.fill(meme,-1);
//        int mem = series.fibonacci(n,meme);
//        int dpAns = series.fibonacciDP(n);
        int dpAns = series.fibonacciDPSpaceOp(n);
        System.out.println(dpAns);
    }
}
