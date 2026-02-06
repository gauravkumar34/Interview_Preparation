package DynamicProgramming.MatrixChainMultiplication;
import java.util.*;
public class MCM {

//    Input: arr[] = [2, 1, 3, 4]
//    Output: 20

//    reverse  https://www.geeksforgeeks.org/problems/matrix-chain-multiplication0303/1
    int mcm_reverse(int[] arr, int i, int j){
        // base case
        if( i>= j ) return 0;
        int min_value = Integer.MAX_VALUE;
        for(int k = i; k <= j-1; k++){ // k=j-1 and i= 1 bcz at k=j is empty arr so not allowed empty arry

            int tmp_ans  = mcm_reverse(arr,i,k) + mcm_reverse(arr,k+1,j) + arr[i-1] * arr[k] *arr[j];
//          last equation bcz of mcm_rev1 and mcm_rev2 both are matrix and cost of that matrix is last eqn
            min_value = Math.min(min_value,tmp_ans);
        }
        return min_value;
    }

//    Memoization
    int mcm_memo(int[] arr, int i, int j,int[][] dp){
        if(i>=j) return 0;

        if(dp[i][j] != -1)
            return dp[i][j];
        int min = Integer.MAX_VALUE;
        for(int k = i ;k < j;k++){
            int temp = mcm_memo(arr,i,k,dp) + mcm_memo(arr, k+1,j,dp) + arr[i-1] * arr[k] * arr[j];
            min = Math.min(min,temp);
        }
        return dp[i][j]=min;
    }
    public static void main(String args[]){
        MCM mcm = new MCM();
        int[] arr = {5, 10, 10, 5, 6, 8};
        int i=1, j=arr.length-1;
        int n = arr.length;
        // global dp array for memo
        int[][] dp = new int[n][n];

        for (int z = 0; z < dp.length; z++) {
            Arrays.fill(dp[z], -1);
        }
        System.out.println(
                mcm.mcm_memo(arr,i,j,dp)
        );
    }
}
