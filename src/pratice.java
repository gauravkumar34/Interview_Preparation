import java.util.*;
public class pratice {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if(nums1.length == 0 || nums2.length == 0)
            return;
        int i = m-1,j=n-1,k=m + n -1;

        while(i >= 0 && j >= 0){
            if(nums1[i] > nums2[j] ){
                nums1[k] = nums1[i];
            i--;
            } else{
                nums1[k] = nums2[j];
            j--;
            }
            k--;
        }
        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
        System.out.println();
        for (int c:nums1){
            System.out.print(c + " ");
        }
//        for (int c:nums2){
//            System.out.print(c + " ");
//        }
    }
    public int removeElement(int[] nums, int val) {
            int left=0, count=0,right=nums.length-1;
            while (right>=0 && left <= right){
                if(nums[right] == val)
                    right--;
                else if(nums[left]==val){
                    int temp = nums[left];
                    nums[left] = nums[right];
                    nums[right] =temp;
                    left++;
                    right--;
                }else{
                    left++;
                }
            }
        for (int c:nums){
            if(c!=val)
                count++;
            System.out.print(c + " ");
        }
        System.out.println();
        System.out.println(count);
            return count;
    }
    public int removeDuplicates(int[] arr) {
        int j=0;
        for (int i = 1; i < arr.length; i++) {
            if(arr[j]!=arr[i]){
                arr[++j] = arr[i];
            }
        }
        for (int c:arr){
//            if(c!=val)
//                count++;
            System.out.print(c + " ");
        }
        return ++j;
    }
    public void sortColors(int[] nums) {
        //RED WHITE BLUE 0,1,2
        int left = 0, right = nums.length - 1, mid=0;
        while (mid <= right){
            switch (nums[mid]){
                case 0:
                    swap(nums,left,mid);
                    left++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swap(nums,mid,right);
                    right--;
                    break;
            }
        }
        for (int c : nums) {
            System.out.print(c + " ");
        }
    }
    public void swap(int[] nums, int left, int right){
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }
    public int uniquePaths(int m, int n) {
//        m = 3; n = 7

        // dp[i][j] => Number of ways to reach (n-1),(m-1) from i,j with condition
        // i.e it can only move bottom and right;

        int[][] dp = new int[m][n];

        // bases
        for(int i=m-1;i>=0;i--)
            dp[i][n-1] = 1;
        for(int j=n-1;j>=0;j--)
            dp[m-1][j] = 1;

        // start filling matrix from m-1,n-1 to 0,0;
        for(int i=m-2;i>=0;i--){
            for(int j=n-2;j>=0;j--){
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        }
        return dp[0][0];
    }
    public void minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];
        int colSum =0;
        int rowSum =0;
        for(int i = m-1;i>=0;i--){
            colSum += grid[i][n-1];
            dp[i][n-1] = colSum;
        }
        for(int j=n-1;j>=0;j--){
            rowSum += grid[m-1][j];
            dp[m-1][j] = rowSum;
        }
        for(int[] i:dp)
            System.out.println(Arrays.toString(i));

    }
    public static void main(String[] args) {
        pratice pratice = new pratice();
        int[] nums1 = new int[]{1,2,0};
//        int[] nums2 = new int[]{1,2,3};
        int m=3;
//        pratice.merge(nums1,m,nums2,n);
//        pratice.sortColors(nums1);
        pratice.minPathSum(new int[][]{{1,3,1},{1,5,1},{4,2,1}});
    }
}
