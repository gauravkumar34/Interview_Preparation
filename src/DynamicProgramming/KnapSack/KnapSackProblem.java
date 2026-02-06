package DynamicProgramming.KnapSack;
import java.util.*;
public class KnapSackProblem {
    // recursion
    int knapsackRC(int[] wt, int[] val, int w, int n){
        // base case
        if(w == 0 || n == 0)
            return 0;
        // max profit
        if(wt[n-1] <= w){
            return Math.max(val[n-1] + knapsackRC(wt,val,w-wt[n-1],n-1),knapsackRC(wt,val,w,n-1));
        }
        return knapsackRC(wt,val,w,n-1);
    }

    // memoization bottom - up approach
    int knapsackMemo(int[] wt, int[] val, int w, int n, int[][] dp){
//        why 2D-> array-> bcz W and {val[],wt[]} both are changes
        // base case
        if(w == 0 || n == 0)
            return 0;

        if(dp[n][w] != -1)
            return dp[n][w];

        if(wt[n-1]<=w)
            return dp[n][w] = Math.max(val[n-1]+knapsackMemo(wt,val,w-wt[n-1],n-1,dp),knapsackMemo(wt,val,w,n-1,dp));
        return  dp[n][w] = knapsackMemo(wt,val,w,n-1,dp);
    }


    // top-down knapsack
    int knapsackTD(int[] wt, int[] val, int w, int n){
        if(w == 0 || n == 0)
            return 0;
        int[][] dp = new int[n+1][w+1];

        for(int i=0;i<=n;i++)
            dp[i][0] = 0;

        for(int j=0;j<=w;j++)
            dp[0][j] = 0;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=w;j++){
                if(wt[i-1] <= j){
                    int take= dp[i-1][j-wt[i-1]];
                    int notTake = dp[i-1][j];
                    dp[i][j] = Math.max(val[i-1]+take,notTake);
                }
                else
                    dp[i][j]=dp[i-1][j];
            }
        }
        return dp[n][w];
    }

    public static void main(String args[]) {
        KnapSackProblem knapSack = new KnapSackProblem();
        int[] val = {1,2,3};
        int[] wt = {4,5,1};
        int n = wt.length;
        int w = 4;

        int[][] dp = new int[n+1][w+1];
        for(int[] d :dp)
            Arrays.fill(d,-1);

        System.out.println(knapSack.knapsackRC(wt,val,w,n));
        System.out.println(knapSack.knapsackMemo(wt,val,w,n,dp));
        System.out.println(knapSack.knapsackTD(wt,val,w,n));

    }
}
