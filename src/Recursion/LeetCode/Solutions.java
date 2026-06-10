package Recursion.LeetCode;

import java.util.ArrayList;
import java.util.List;

public class Solutions implements Questions{
    @Override
    public int totalNumbers(int[] digits) {
        int count=0;
        for (int i=0;i<digits.length;i++){
            for (int j = i+1; j <digits.length ; j++) {
                for (int k = j+1; k <digits.length ; k++) {
                    if((digits[i]*100 + digits[j]*10 + digits[k]) % 2 == 0){
                    System.out.println(digits[i] + " " + digits[j] + " " + digits[k] );
                        count++;
                    }
                }
            }
        }
        System.out.println(count + "count");
        return count;
    }
    @Override
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>  result = new ArrayList<>();
        helperSubset(nums,0,new ArrayList<>(),result);
        return result;
    }
    private void helperSubset(int[] nums, int start, List<Integer> curr,List<List<Integer>>  result){
        if(start == nums.length){
            result.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[start]);
        helperSubset(nums,start+1,curr,result);
        curr.remove(curr.size()-1);
        helperSubset(nums,start+1,curr,result);
    }

    @Override
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        helperCombinationSum(candidates, target, 0,new ArrayList<>(), result);
        System.out.println(result);
        return result;
    }

    private void helperCombinationSum(int[] candidates, int target, int startIndex, List<Integer> curr, List<List<Integer>> result){
        if(target == 0){
            result.add(new ArrayList<>(curr));
            return;
        }
        if(target < 0 || startIndex == candidates.length ){
            return;
        }

        curr.add(candidates[startIndex]);
        helperCombinationSum(candidates, target - candidates[startIndex],startIndex,curr,result);
        curr.remove(curr.size()-1);
        helperCombinationSum(candidates, target,startIndex+1,curr,result);
    }

    @Override
    public void printSubsetOfString(String str) {
        printSubset(str,"");
    }
    void printSubset(String str, String ans){
        if(str.length() == 0){
            System.out.println(ans);
            return;
        }

        for (int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            String ros = str.substring(0,i) + str.substring(i+1);
            printSubset(ros,ans+ch);
        }
    }

    public static void main(String[] args) {
        Questions questions = new Solutions();

        //questions.combinationSum(new int[]{2,3,6,7},7);
        questions.printSubsetOfString("abc");
    }
}
