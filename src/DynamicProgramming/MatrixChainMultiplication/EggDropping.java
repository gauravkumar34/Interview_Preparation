package DynamicProgramming.MatrixChainMultiplication;
import java.util.*;
public class EggDropping {
    // LC:- 1884
//    recursion
    private int minNoWaysToEggBreakRC(int e, int f){
        // base condition
        if(e == 1 || f == 0 || f == 1)
            return f;
        int minWays = Integer.MAX_VALUE;
        for(int k=1; k<=f;k++){
            int low = minNoWaysToEggBreakRC(e-1,k-1);
            int high = minNoWaysToEggBreakRC(e,f-k);
            int temp = 1 + Math.max(low,high); // MAX bcz of finding worst floor case;
            minWays = Math.min(minWays,temp); // MIN bcz of finding min ways;
        }
        return minWays;
    }

//    memoization
    private int minNoWaysToEggBreakMemo(int e,int f, int[][] dp){
        // base conditions
        if(e == 1 || f == 0 || f == 1)
            return f;

        if(dp[e][f] != -1)
            return dp[e][f];

        int minWays = Integer.MAX_VALUE;
        for(int k=1;k<=f;k++){
            int low = minNoWaysToEggBreakMemo(e-1,k-1,dp);
            int high = minNoWaysToEggBreakMemo(e, f-k,dp);
            int temp = 1 + Math.max(low,high);
            minWays =Math.min(minWays,temp);
        }
        return dp[e][f] = minWays;
    }
//   memoization further optimization
    private int minNoWaysToEggBreakMemoOP(int e,int f, int[][] dp){
        // base conditions
        if(e == 1 || f == 0 || f == 1)
            return f;

        if(dp[e][f] != -1)
            return dp[e][f];

        int minWays = Integer.MAX_VALUE;
        for(int k=1;k<=f;k++){
            int low;int high;
            if(dp[e-1][k-1] != -1)
                low = dp[e-1][k-1];
            else {
                low = minNoWaysToEggBreakMemoOP(e-1,k-1,dp);
                dp[e-1][k-1] = low;
            }

            if(dp[e][f-k] != -1)
                high = dp[e][f-k];
            else {
                high = minNoWaysToEggBreakMemoOP(e,f-k,dp);
                dp[e][f-k] = high;
            }
            int temp = 1 + Math.max(low,high);
            minWays =Math.min(minWays,temp);
        }
        return dp[e][f] = minWays;
    }
    public static void main(String[] args){
        EggDropping ed = new EggDropping();
        int egg = 9;
        int floor = 5000;
        int[][] dp =new int[egg+1][floor+1];
        for(int[] d: dp)
            Arrays.fill(d,-1);
        int ans = ed.minNoWaysToEggBreakRC(2,5);
        int ansMemo = ed.minNoWaysToEggBreakMemo(egg,floor,dp);
        System.out.println(ansMemo);
    }
}
