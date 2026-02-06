package SlidingWindow;

import java.util.List;

public interface SlidingWindow {
    int lengthOfLongestSubstring(String s);

    // Method to find the maximum sum of a subarray of a given size
    double maxSubArrayForAWindow(int[] nums, int k);

    // Method to find the first negative number in every subarray of a given size
    int[] findFirstNegativeSubArrayForAWindow(int[] nums, int k);

    // Method to find the maximum sliding window
    int[] maxSlidingWindow(int[] nums, int k);

    // Method to find the count of occurrences of anagrams in a string
    int findCountOccurrencesOfAnagrams(String s, String p);

    // Method to find the minimum length of a subarray such that its sum >= target
    int minSubArrayLen(int[] nums, int target);

    // Method to find the largest subarray with sum <= k
    int largestSubArrayK(int[] nums, int k);

    // Method to find the length of the longest substring with all unique characters
    int longest_all_unique_characters(String s);

    // Method to find the length of the longest substring with exactly k unique characters
    int longest_k_unique_characters(String s, int k);

    // Method to find the total number of elements in the first k subarrays
    int totalElements(int[] nums, int k);

    // Method to find the maximum length of a substring that can be achieved by replacing at most `k` characters
    int characterReplacement_BruteForce(String s, int k);

    // Method to find the next lexicographically greater permutation of numbers
    void nextPermutation(int[] nums);
    long maximumSubarraySum(int[] nums, int k);
//    https://leetcode.com/problems/find-all-anagrams-in-a-string/
    List<Integer> findAnagrams(String s, String p);
//    https://leetcode.com/problems/permutation-in-string/description/
    public boolean checkInclusion(String s1, String s2);
    public int k_differnce( int[] input, int target);
    List<List<Integer>> solve(int[]  input1, int[] input2, int k);
}
