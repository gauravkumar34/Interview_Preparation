package DynamicProgramming;

public class LongestIncreasingSubsequence {
    int usingdp(int[] array){
        int[] dp = new int[array.length];
        dp[0] = 1;
        int max = Integer.MIN_VALUE;
        for(int i=1;i<array.length;i++){
            if(array[i-1] > array[i])
                dp[i] = dp[i-1];
            else
                dp[i] = 1+max;
            max = Math.max(dp[i],max);
        }
        return max;
    }
    public static void main(String[] args) {

    }
}
