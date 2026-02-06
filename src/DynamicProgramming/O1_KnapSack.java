package DynamicProgramming;

import java.util.Arrays;

public class O1_KnapSack {
    // recursion
    int knapsack(int[] wt, int[] val, int w, int n){
        if(n == 0 || w == 0)
            return 0;
        if(wt[n-1] <= w){
            return Math.max(
                    val[n-1] + knapsack(wt,val,w - wt[n-1],n-1),
                    knapsack(wt,val,w,n-1)
            );
        }
        return knapsack(wt,val,w,n-1);
    }

    // memoization
    int knapsackM(int[] wt, int[] val, int w, int n,int[][] dp){
        if(n == 0 || w == 0)
                return 0;
        if(dp[n][w]!=-1){
            return dp[n][w];
        }
        if(wt[n-1] <= w){
            return  dp[n][w] = Math.max(
                    val[n-1] + knapsackM(wt,val,w - wt[n-1],n-1,dp),
                    knapsackM(wt,val,w,n-1,dp)
            );
        }
        return  dp[n][w] = knapsackM(wt,val,w,n-1,dp);
    }
    public int longestCommonSubsequence(String x, String y) {
        int n = y.length(), m = x.length();
        if(x == "" || y == "")
            return 0;
        int[][] dp = new int[m+1][n+1];
        for(int i=0; i<m+1;i++)
            dp[i][0] = 0;
        for(int i=0; i<n+1;i++)
            dp[0][i] = 0;
        for(int i=1; i <m+1;i++){
            for(int j =1;j < n+1;j++ ){
                if(x.charAt(i-1) == y.charAt(j-1))
                    dp[i][j] =1 + dp[i-1][j-1];
                else
                    dp[i][j] = Math.max( dp[i-1][j],dp[i][j-1]);
            }
        }
        return  dp[m][n];
    }
    public int uniquePaths(int m, int n) {
        if(m == 0 || n == 0)
                return 1;
        int[][] dp = new int[m+1][n+1];
        for(int i =0 ;i < m+1;i++)
            dp[i][0]=1;
        for(int i =0 ;i < n+1;i++)
            dp[0][i]=1;
        for (int i=1;i<n+1;i++){
            for(int j=1;j<m+1;i++){
                if(i == n || j == m){
                    dp[i][j] = 1;
                }else{
                    dp[i][j] = Math.max(1+dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
    }
    public static void main(String[] args) {
        O1_KnapSack knapSack =new O1_KnapSack();
        int[] wt = new int[]{1,3,4,5};
        int[] val = new int[]{1,4,5,7};
        int w = 7;
        int n =wt.length;
        int[][] dp= new int[n+1][w+1];
        for (int[] i:dp){
            Arrays.fill(i,-1);
        }
//        int result = knapSack.knapsack(wt,val,w,n);
        int result = knapSack.knapsackM(wt,val,w,n,dp);
        System.out.println(result);
    }
}
