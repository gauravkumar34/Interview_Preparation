package Recursion.Kunal;

import java.util.ArrayList;

public class Recursion_L3_Arrays {

    public static void main(String[] args) {
        Recursion_L3_Arrays r3 = new Recursion_L3_Arrays();
        int[] nums = {9,10,1,2,3,4,5,6,7,8};
//        System.out.println(r3.findArrayIsSorted(nums));
//        System.out.println(r3.findItemInArrayLinearSearch(nums,31,0));
        ;
//        System.out.println(r3.findAllIndexItemInArrayListLinearSearch(nums,31,0));
  int ans= r3.findTargetBinarySearchWithRotatedArray(nums,1,0,nums.length-1);
        System.out.println(ans);
    }

    private boolean findArrayIsSorted(int[] nums){
        boolean result = helperSorted(nums, 0);
        return result;
    }
    private boolean helperSorted(int[] nums, int index){
        if(index == nums.length -1) return true;
        // Approach 1
//        if(nums[index] > nums[index+1]) return false;
//        else{
//            return helperSorted(nums, index+1);
//        }
        // Approach 2
        return nums[index] < nums[index+1] && helperSorted(nums,index+1);
    }

    private boolean findItemInArrayLinearSearch(int[] nums, int target,int index){
        if(index == nums.length-1 && nums[index]!=target)return false;
        if(nums[index] == target) return true;
        else{
         return findItemInArrayLinearSearch(nums,target,index+1);
        }
    }
    private static ArrayList<Integer> allIndex = new ArrayList<>();
    private void findAllIndexItemInArrayLinearSearch(int[] nums, int target,int index){
        if(index == nums.length-1 && nums[index]!=target)return;
        if(nums[index] == target){
            allIndex.add(index);
        }
            findAllIndexItemInArrayLinearSearch(nums,target,index+1);
    }
    // VVVIMP
    private ArrayList<Integer> findAllIndexItemInArrayListLinearSearch(int[] nums, int target,int index){
        ArrayList<Integer> list = new ArrayList<>();
        if(index == nums.length)return list;
        if(nums[index] == target){
            list.add(index);
        }
        ArrayList<Integer> answerForBelowList = findAllIndexItemInArrayListLinearSearch(nums,target,index+1);
        list.addAll(answerForBelowList);
//        System.out.println(list);
        return list;
    }
    // VVVIMP
    private int findTargetBinarySearchWithRotatedArray(int[] nums,int target,int left, int right){
        if(left > right) return -1;
        int mid = left + (right - left)/2;
        if(target == nums[mid]){
            return mid;
        }
        if(nums[left] <=nums[mid]){
            if(nums[mid+1] >= nums[left] && target <= nums[mid] ){
                return  findTargetBinarySearchWithRotatedArray(nums,target,left,mid-1);
            } else{
                return findTargetBinarySearchWithRotatedArray(nums,target,mid+1,right);
            }
        }
        if(target >=nums[mid] && target <= nums[right]){
               return findTargetBinarySearchWithRotatedArray(nums,target,mid+1,right);
        }
        return findTargetBinarySearchWithRotatedArray(nums,target,left,mid-1);
    }
}
