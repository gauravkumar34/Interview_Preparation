package Recursion.Kunal;

import java.util.ArrayList;
import java.util.List;

public class Subsets {
    static List<List<Integer>> result;
    List<List<Integer>> subsets(int[] A) {
        // add your logic here
        result = new ArrayList<>();
        _helper(A,0, new ArrayList<>());
        return result;

    }
    private void _helper(int[] nums,int start, List<Integer> curr){
        if(nums.length == start){
            System.out.println(curr);
            result.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[start]);
        _helper(nums,start+1,curr);
        curr.remove(curr.size()-1);
        _helper(nums,start+1,curr);
    }

    public static void main(String[] args) {
        Subsets subsets = new Subsets();
        subsets.subsets(new int[]{1,2,3});
        System.out.println(result);
    }
}
