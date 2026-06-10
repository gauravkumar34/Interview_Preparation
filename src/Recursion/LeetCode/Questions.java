package Recursion.LeetCode;

import java.util.List;

public interface Questions {

//https://leetcode.com/problems/unique-3-digit-even-numbers/?envType=problem-list-v2&envId=recursion
    public int totalNumbers(int[] digits);
    //subset
    public List<List<Integer>> subsets(int[] nums);
    // combination sum
    public List<List<Integer>> combinationSum(int[] candidates, int target);
    public void printSubsetOfString(String str);
}
