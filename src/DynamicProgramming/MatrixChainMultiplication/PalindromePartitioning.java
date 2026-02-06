package DynamicProgramming.MatrixChainMultiplication;
import java.util.*;
public class PalindromePartitioning {
    // recursion https://leetcode.com/problems/palindrome-partitioning-ii/
//    https://www.interviewbit.com/problems/palindrome-partitioning-ii/
    int pp_recursion(String s, int i, int j){
        if(i>=j) return 0;
        if(isPalindrome(s,i,j))
            return 0;
        int min =Integer.MAX_VALUE;
        for(int k =i; k<j;k++){
            int temp = pp_recursion(s,i,k) + pp_recursion(s,k+1,j) + 1;
            //   System.out.println(min);
            min = Math.min(min,temp);
        }
        return min;
    }
    boolean isPalindrome(String s, int i, int j){
        while(i<j){
            if(s.charAt(i) != s.charAt(j)){

                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    // Memoization - 1
    int pp_memo(String s, int i, int j, int[][] dp){
        if(i>=j) return 0;
        if(isPalindrome(s,i,j))
            return 0;
        if(dp[i][j] != -1)
            return dp[i][j];
        int min =Integer.MAX_VALUE;
        for(int k =i; k<j;k++){
            int temp = pp_memo(s,i,k,dp) + pp_memo(s,k+1,j,dp) + 1;
            min = Math.min(min,temp);
        }
        return dp[i][j] = min;
    }

    // Memoization - 2
    int pp_memo2(String s, int i, int j, int[][] dp){
        if(i>=j) return 0;
        if(isPalindrome(s,i,j))
            return 0;
        if(dp[i][j] != -1)
            return dp[i][j];
        int min =Integer.MAX_VALUE;
        for(int k =i; k<j;k++){
            int left = dp[i][k] != -1 ? dp[i][k]:pp_memo2(s,i,k,dp); // check already in dp array or not
            int right = dp[k+1][j] !=-1 ? dp[k+1][j]:pp_memo2(s,k+1,j,dp);
            min = Math.min(min,left+right+1);
        }
        return dp[i][j] = min;
    }
    public static void main(String args[]) {
        PalindromePartitioning mcm = new PalindromePartitioning();
        String str = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaabbaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        int n = str.length();
        int[][] dp = new int[n][n];
        for(int[] d :dp){
            Arrays.fill(d,-1);
        }
//        int ans = mcm.pp_recursion("aab",0,2);
        int ans = mcm.pp_memo2(str,0,n-1,dp);
        System.out.println(ans);
    }
}
