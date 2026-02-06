package Recursion.Kunal;

import java.util.Arrays;

public class MergeSort {
    /*
    *  divide array into 2 parts
    *  Get both part sorted via recursion
    *  merge two sorted parts
    * */
    public static void main(String[] args) {
        int[] nums = {9,10,1,2,3,4,5,6,7,8};
        MergeSort r = new MergeSort();
        System.out.println(Arrays.toString(nums));
    }
}
