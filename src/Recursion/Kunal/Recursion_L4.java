package Recursion.Kunal;

import java.util.Arrays;

//https://www.youtube.com/watch?v=ymgnIIclCF0&list=PL9gnSGHSqcnr_DxHsP7AW9ftq0AtAyYqJ&index=29
public class Recursion_L4 {

    public static void main(String[] args) {
        int[] nums = {9,10,1,2,3,4,5,6,7,8};
    Recursion_L4 r = new Recursion_L4();
//        r.printPattern(4,0);
//        r.printNormalTrianle(4,0);
        r.selectionSort(nums,nums.length,0,0);
        System.out.println(Arrays.toString(nums));
    }

    private void printPattern(int r, int c){
        /*
        * * * *
        * * *
        * *
        *
        */
        if(r==0)
            return;
        if(c < r){
            System.out.print('*');
            printPattern(r,c+1);
        } else{
            System.out.println();
            printPattern(r-1,0);
        }

    }
    private void printNormalTrianle(int r, int c){
        /*
         *
         **
         ***
         ****
         */
        if(r==0)
            return;
        if(c < r){
            printNormalTrianle(r,c+1);
            System.out.print('*');
        } else{
            printNormalTrianle(r-1,0);
            System.out.println();
        }

    }
    private void bubbleSort(int[] nums,int r, int c){
//        bubbleSort :-  check adjacent element and swap
        if(r==0)
            return;
        if(c < r){
            if(nums[c] > nums[c+1]){
                int temp = nums[c];
                nums[c]  = nums[c+1];
                nums[c+1] = temp;
            }
            bubbleSort(nums,r,c+1);
        } else{
            bubbleSort(nums,r-1,0);
            }
    }
    private void selectionSort(int[] nums,int r, int c, int maxIndex){
/*        selectionSort :-  check largest element in sub-array
            and swap with last index and lastIndex-- */
        if(r==0)
            return;
        if(c < r){
            if(nums[c] > nums[maxIndex]){
            selectionSort(nums,r,c+1,c);
            } else{
           selectionSort(nums,r,c+1,maxIndex);
            }
        } else{
            int temp = nums[maxIndex];
            nums[maxIndex] = nums[r-1];
            nums[r-1] = temp;
           selectionSort(nums,r-1,0,0);
        }
    }
}
