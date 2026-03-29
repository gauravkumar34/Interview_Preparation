import BinarySearch.BinarySearch;
import BinarySearch.BinarySearchImpl;
import HashMap.HashMapI;
import HashMap.HashMapImpl;
import LinkedList.LeetCode.LinkedListImpl;
import LinkedList.LeetCode.LinkedListIn;
import Practice.Practice;
import Recursion.LeetCode.Questions;
import Recursion.LeetCode.Solutions;
import SlidingWindow.SlidingWindow;
import Stack.StackQues;
import Stack.StackQuesImpl;
import String.StringLC;
import String.StringLCImpl;
import Practice.PracticeImpl;
import SlidingWindow.SlidingWindowImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//https://workat.tech/problem-solving/topics/linked-lists/practice?status=all
public class Main {
    public static void main(String[] args) {
        int[] arr = {0,2,2};
        int[] dep = {1740,1110,2238,1535,2323};
        int[] rotatedArr = {30,11,23,4,20};
        int[] piles = {1,10,3,10,2}; int h = 3;
        int n = arr.length;
        int s=0, e=n-1;
        int k = 6;
        int ans = 0;
        String ques = "(()())(())";
        BinarySearch bs = new BinarySearchImpl();
        StringLC str = new StringLCImpl();
        StackQues stk = new StackQuesImpl();
        Practice practice = new PracticeImpl();
        LinkedListIn linkedListIn =new LinkedListImpl();
        Questions rec = new Solutions();
        SlidingWindow slidingWindow = new SlidingWindowImpl();
        HashMapI hashMap = new HashMapImpl();
//        System.out.println(rec.totalNumbers(arr));
//        ans  = bs.binarySearch(arr,k);
//        ans  = bs.binarySearchRecursion(arr,k,s,e);
//        ans  = bs.findFirstOccurrence(arr,k);
//        ans  = bs.findLastOccurrence(arr,k);
//        ans = bs.countTargetOccurrence(arr,k);
//        ans = bs.insertionPositionTargetElement(arr,k);
//        ans = bs.findTargetInRotatedSorted(rotatedArr,k);
//        ans = bs.findPivotInRotatedSorted(rotatedArr);
//        System.out.println(ans);
//        System.out.println(bs.findTargetInRotatedSortedII(rotatedArr,k));
//        System.out.println(bs.singleNonDuplicate(arr));
//        System.out.println(bs.findKthPositive(arr,k));
//        System.out.println(bs.findMaximumInRotatedSorted(rotatedArr));
//        System.out.println(bs.findPeakElement(rotatedArr));
//        System.out.println(bs.minEatingSpeed(piles,h));
//        System.out.println(bs.minDays(piles,h,k));
//        System.out.println(str.removeOuterParentheses(ques));
//        System.out.println(stk.nextLargerElement(arr));
//        System.out.println(stk.prevLargerElement(arr));
//        System.out.println(stk.prevSmallerElement(arr));
//        System.out.println(stk.nextSmallerElement(arr));
//        System.out.println(stk.next(arr));
//        System.out.println(stk.largestRectangleArea(arr));
//        System.out.println(str.maxFrequency(arr,k));
//        System.out.println(bs.smallestDivisor(arr,k));
//        System.out.println(practice.firstMissingPositive(arr));
//        System.out.println(practice.reverseBits(10));
//        printArray(practice.countBits(5));
//        System.out.println(practice.findAllPairs(arr,k));
//        List<int[]> result = practice.findAllPairs(arr,k);
//
//        // Print out the pairs
//        for (int[] pair : result) {
//            System.out.println("Pair: [" + pair[0] + ", " + pair[1] + "]");
//        }
//        ;
//        System.out.println(practice.maxNumberOfBalloons("loonbalxballpoon"));
//        System.out.println(practice.numIdenticalPairs(arr));
//        System.out.println(practice.isIsomorphic("bbbaaaba","aaabbbba"));
//         SlidingWindow slidingWindow = new SlidingWindowImpl();
//        System.out.println(slidingWindow.findAnagrams("cbaebabacd","abc"));
//        test();
//        printArray(practice.intersection(new int[]{1,2,2,1},new int[]{2,2}));
//        System.out.println(practice.findDuplicate(arr));
//        practice.productExceptSelf(arr);
//    int res = findPlatform(arr,dep);
//        System.out.println(practice.countPrimes(499979));
//        System.out.println(res  + " res");
//        System.out.println(practice.numSubarraysWithSum(arr,2));
//        String name = "Gaurav Kumar";
//        System.out.println( slidingWindow.k_differnce(new int[]{1,3,1,5,4},0));
//        System.out.println(hashMap.subarraySum(new int[]{1,1,1},2));
//        System.out.println(hashMap.maxPoints(new int[][]{
//                {1, 1},
//                {3, 2},
//                {5, 3},
//                {4, 1},
//                {2, 3},
//                {1, 4}}));
//        System.out.println(hashMap.maxLen(new int[]{15,-2,2,-8,1,7,-1,1,10,23}));
//        System.out.println(hashMap.LongestConsecutiveSequence(new int[]{9,1,4,7,3,-1,0,5,8,-1,6}));
//        System.out.println(stk.celebrity(new int[][]{{0,1,0},{0,0,0},{0,1,0}}));
//        System.out.println(solve("bbbab"));
        isSubsetSum(new int[]{1,2,7},10);

    }
    static boolean isSubsetSum(int arr[], int sum) {
        // code here
        int n = arr.length;
        boolean[][] dp = new boolean[n+1][sum+1];
        for(int i=0;i<=n;i++){
            for(int j=0;j<=sum;j++){
                if(i == 0)
                    dp[i][j] = false;
                if(j == 0)
                    dp[i][j] = true;
            }
        }
        for(int i=1;i<=n;i++){
            for(int j=1; j <=sum;j++){
                if(arr[i-1] <= j)
                    dp[i][j] = (dp[i-1][j - arr[i-1]] || dp[i-1][j]);
                else
                    dp[i][j] = dp[i-1][j];
            }
        }
        for(boolean[] num : dp)
            System.out.println(Arrays.toString(num));

        return dp[n][sum];
    }
    public static void test(){
        List<String> words  = Arrays.asList("Apple", "Banana", "Strawberry");
        char str = 'a';
        for(int i=0; i<words.size();i++){
            int count =0;
            int j=0;
            String w = words.get(i);
            while(j<words.get(i).length()){
                if(w.charAt(j) == 'a' || w.charAt(j) == 'A'){
                    count++;
                }
                j++;
            }
            System.out.println(count + " " + words.get(i));
        }
    }
    public static void printArray(int[] nums){
        for (int c: nums){
            System.out.print(c + " ");
        }
    }
    static int findPlatform(int arr[], int dep[]) {
        Arrays.sort(arr);
        Arrays.sort(dep);
        // add your code here
//        int plateform =0,j=0;
//        for (int i =0; i<dep.length;i++){
//            int oplateform = 0;
//            while (j<arr.length && dep[i]>arr[j]){
////                System.out.println(arr[j]);
//                if(dep[i]>arr[j]){
//                    oplateform++;
//                }
//                j++;
//            }
//            plateform = Math.max(plateform,oplateform);
//        }
//        return plateform;
        int i=1,j=0,res=1,plt=1;

        while (i< arr.length && j <arr.length){
            if(arr[i] <= dep[j]){
                res++;
                i++;
            } else if (arr[i]>arr[j]){
                res--;
                j++;
            }
            if(res > plt){
                plt = res;
            }
        }
        return plt;

    }
    static int solve(String x) {
        int m = x.length();

        // Reverse string
        StringBuilder sb = new StringBuilder(x);
        String y = sb.reverse().toString();

        int[][] dp = new int[m][m];

        // Fill dp from bottom-right → top-left
        for (int i = m - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {

                if (x.charAt(i) == y.charAt(j)) {
                    if (i == m - 1 || j == m - 1)
                        dp[i][j] = 1;                    // last row or last column
                    else
                        dp[i][j] = 1 + dp[i + 1][j + 1];
                } else {
                    int down = (i == m - 1) ? 0 : dp[i + 1][j];
                    int right = (j == m - 1) ? 0 : dp[i][j + 1];
                    dp[i][j] = Math.max(down, right);
                }
            }
        }
        for (int[] i : dp)
            System.out.println(Arrays.toString(i));
        return dp[0][0];   // LCS result
    }

}