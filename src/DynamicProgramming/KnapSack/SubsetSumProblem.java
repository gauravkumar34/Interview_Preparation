package DynamicProgramming.KnapSack;
import java.util.*;
public class SubsetSumProblem {
    // recursion
    public static boolean subsetProblem(int[] arr,int sum, int n){
        if(sum == 0)
            return true;
        if(n == 0)
            return false;

        if (arr[n - 1] > sum) {
            return subsetProblem(arr,  sum,n - 1);
        }
        return subsetProblem(arr,sum-arr[n-1], n-1) || subsetProblem(arr, sum, n-1);
    }

    // top down
    public static boolean subsetProblemTD(int[] arr, int sum, int n){
        boolean[][] dp = new boolean[n+1][sum+1];

        // Base cases:
        for (int i = 0; i <= n; i++) dp[i][0] = true;  // sum 0 achievable
        for (int j = 1; j <= sum; j++) dp[0][j] = false; // no items to make sum

        // code for inner portions
        for(int i=1;i<n+1;i++){
            for(int j=1;j<sum+1;j++){
                if(arr[i-1] <= j)
                    dp[i][j] = dp[i-1][j - arr[i-1]] || dp[i-1][j];
                else
                    dp[i][j] = dp[i-1][j];
            }
        }
        return dp[n][sum];
    }

    // LC 416
    public static boolean canEqualPartition(int[] nums) {
        int sum = 0;
        for(int i:nums)
            sum+=i;
        if(sum%2!=0) return false;
        return subsetProblemTD(nums,sum/2,nums.length);
    }

    // Count of subset sum with GIVEN sum; //https://www.geeksforgeeks.org/dsa/count-of-subsets-with-sum-equal-to-x/
    public static  int countOfSubsetSumWithTarget(int[] nums, int sum){
        int n = nums.length;
        if (n == 0) return (sum == 0) ? 1 : 0;
        // dp[i][j] is count of subset sum at ith positions
        int[][] dp = new int[n+1][sum+1];

        // base case in i=0 position is 0 and j=0 position 1;
        for(int i=0; i<= n;i++){
            dp[i][0] = 1;
        }
        for(int j=1; j <=sum;j++)
            dp[0][j] = 0;

        // now i=0 is filled so we start with i=1 and j=1
        for(int i=1; i<n+1;i++){
            for(int j=0;j<sum+1;j++){
                // we have choice to select the item or not;
                if(nums[i-1] == 0){
                    dp[i][j] = dp[i-1][j] * 2;   // FIX 2 → zero doubles ways
                }
                else if(nums[i-1] <= j){
                    dp[i][j] = dp[i-1][j - nums[i-1]] + dp[i-1][j]; // [j - nums[i-1]] bcz of once we select the item then we have to subtract from sum;
                } else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        // already tell that ith and jth hold the no of subset
        return dp[n][sum];
    }

    // Minimum subset sum difference https://www.geeksforgeeks.org/problems/minimum-sum-partition3317/1
    public static int minimumDifference(int[] nums) {
        int n = nums.length;
        int sum =0;
        for(int i=0;i<nums.length;i++)
                sum+=nums[i];

        // subset sum start
        boolean[][] dp = new boolean[n+1][sum+1];
        for(int i=0;i <= n;i++)
                dp[i][0] = true;
        for(int j=1;j<=sum;j++)
                dp[0][j] = false;
        for(int i=1; i <=n;i++){
            for(int j=1;j<=sum;j++){
                if(nums[i-1] <=j)
                    dp[i][j] = dp[i-1][j-nums[i-1]] || dp[i-1][j];
                else
                    dp[i][j] = dp[i-1][j];
            }
        }
        // subset sum end

        // taking new array to add all possible subset from dp array
        List<Integer> ls = new ArrayList<>();
//        subset first must be under sum/2;
        for(int i=0; i<=sum/2;i++){
            if(dp[n][i] == true)
                ls.add(i);
        }
        // find all min from subset array with range - 2*ls[i]
        int min = Integer.MAX_VALUE;
        for(int i=0;i<ls.size();i++)
            min = Math.min(min,sum - 2*ls.get(i));
        return min;
    }

    // LC:494. Target Sum, Count the number of subset sum with a given difference
    public static int countNoSubsetSumWithDifference(int[] nums, int diff){
        int n = nums.length;
        int sumAll = 0;
        // sum(s1) - sum(s2) = diff;
        // sum(s1) + sum(s2) = sum(nums)
        // 2 * sum(s1) = sum(nums) + diff
        // sum(s1) = (sum(nums) + diff) / 2
        // diff cannot exceed total sum
        for(int i:nums) sumAll+=i;
        if (sumAll < Math.abs(diff) || (sumAll - diff) % 2 != 0)
            return 0;

        // if(sumAll == 0 || diff == 0) return 0;
        int targetSum =  (sumAll - diff)/2;
        //  call the count of subset sum with given target
        return countOfSubsetSumWithTarget(nums, targetSum);
    }



    public static void main(String args[]){
        int[] arr = {6,8,18,3,1};
        int sum = 1;
        System.out.println(
                canEqualPartition(arr)
        );
    }
}
