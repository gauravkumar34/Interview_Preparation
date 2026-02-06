package DynamicProgramming.KnapSack;

public class UnBoundedKnapSackProblems {
//    https://www.geeksforgeeks.org/problems/rod-cutting0840/1
    public int cutRod(int[] price) {
        int n = price.length;
        int[] wt = new int[n];
        for(int i=0;i<n;i++)
            wt[i] =i+1;
        int W = price.length;

        if(W == 0 || n == 0 )
            return 0;
        int[][] dp = new int[n+1][W+1];

        for(int i=0;i<=n;i++)
            dp[i][0] = 0;

        for(int j=0;j<=W;j++)
            dp[0][j] = 0;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=W;j++){
                if(wt[i-1] <= j){
                    dp[i][j] = Math.max(
                            price[i-1]+dp[i][j - wt[i-1]],dp[i-1][j]
                    );
                }
                else
                    dp[i][j] = dp[i-1][j];
            }
        }

        return dp[n][W];

    }
    public int coinChange(int[] coins, int amount) {
        // dp[i][j] it represent the ith coins has min jth amount;
        int n = coins.length;
        int[][] dp = new int[n+1][amount+1];
        int  INF = Integer.MAX_VALUE-1; // for each value we need maximum no of coins that's why int_max-1
        // base case if coins = 0
        for(int i=0;i<=n;i++)
            dp[i][0] = 0;

        for(int j=1;j<=amount;j++)
            dp[0][j] = INF;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=amount;j++){
                if(coins[i-1] <=j){
                    dp[i][j] = Math.min(
                            1+dp[i][j - coins[i-1]],dp[i-1][j]
                    );
                } else
                    dp[i][j] = dp[i-1][j];
            }
        }
        return dp[n][amount] == INF ? -1 :dp[n][amount] ;
    }
    public int change2(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n+1][amount+1];
        int  INF = Integer.MAX_VALUE-1; // for each value we need maximum no of coins that's why int_max-1
        // base case if coins = 0
        for(int i=0;i<=n;i++)
            dp[i][0] = 1;

        for(int j=1;j<=amount;j++)
            dp[0][j] = 0;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=amount;j++){
                if(coins[i-1] <=j){
                    dp[i][j] =
//                            Math.min(
                            dp[i][j - coins[i-1]] + dp[i-1][j];
//                    );
                } else
                    dp[i][j] = dp[i-1][j];
            }
        }
        return dp[n][amount];
    }
//    https://www.educative.io/courses/grokking-dynamic-programming-interview/maximum-ribbon-cut
    public int maxRibbonCut(int[] wt,int W){
        if(W == 0) return 0;
        int n = wt.length;
        int[][] dp = new int[n+1][W+1];
        for(int i=0;i<=n;i++)
            dp[i][0] = 0;
        for(int j=1;j<=W;j++)
            dp[0][j] = -1;
//        dp[i][j] is maximum no of ith length at j no of sizes
        for(int i=1;i<=n;i++){
            for(int j=1;j<=W;j++){
                if(wt[i-1] <= j)
                    dp[i][j] = Math.max(1 + dp[i][j - wt[i-1]],dp[i-1][j]);
                else
                    dp[i][j] = dp[i-1][j];
            }
        }
        return dp[n][W];
    }
    public static void main(String args[]){
        UnBoundedKnapSackProblems ub = new UnBoundedKnapSackProblems();
        int[] arr = {2,3,4,6,8};
        int W = 23;
        int sum = 1;
        System.out.println(
                ub.maxRibbonCut(arr,W)
        );
    }
}
