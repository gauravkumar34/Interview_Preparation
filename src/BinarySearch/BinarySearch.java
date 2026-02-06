package BinarySearch;

public interface BinarySearch {
    int binarySearch(int[] nums, int k);
    int binarySearchRecursion(int[] nums, int target, int start, int end);
    int findFirstOccurrence(int[] nums, int target);
    int findLastOccurrence(int[] nums, int target);
    int countTargetOccurrence(int[] nums, int target);
    int insertionPositionTargetElement(int[] nums, int target);
    int findTargetInRotatedSorted(int[] nums, int target);
    int findPivotInRotatedSorted(int[] nums);
    boolean findTargetInRotatedSortedII(int[] nums, int target);
    int singleNonDuplicate(int[] nums);
    int findKthPositive(int[] arr, int k);
    int findMaximumInRotatedSorted(int [] arr);
//   imp-> https://leetcode.com/problems/find-peak-element/
    int findPeakElement(int[] nums);
//   imp-> https://leetcode.com/problems/koko-eating-bananas/description/
    int minEatingSpeed(int[] piles, int h);
//   imp-> https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/
    int minDays(int[] bloomDay, int m, int k);
//    https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/description/
    int smallestDivisor(int[] nums, int threshold);
}
