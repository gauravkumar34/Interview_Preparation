package Recursion.Kunal;

public class Recursion_L1 {
    /* https://www.youtube.com/watch?v=M2uO2nMT0Bk&list=PL9gnSGHSqcnp39cTyB1dTZ2pJ04Xmdrod&index=1
       1. function calling another function
       2. doing the same things

       IMPORTANT POINTS/STEPS:-
       1. Identify if you can break down problem into smaller problem.
       2. Write the recurrence relation if needed.
       3. Draw the recursion tree
       4. About the tree
            * See the flow of function, how they are getting in stack.
            * Identify & focus on left tree calls and right tree calls.
            * Draw the tree and pointers again & again using pen and paper.
            * Use the debugger to see the flow
        5. See how the value are returned at each step, See where the functions
            call will come out of. In the end you will come out of main function.

       Variables:-
            argument, returns and body of fn.
     */
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7};
        int target =6;
        Recursion_L1 recursionL1 = new Recursion_L1();
//        System.out.println( recursionL1.fibonacciNo(50));
        System.out.println(recursionL1.binarySearch(nums,target,0,nums.length-1));
    }
    private void printNumber(int n){
        if(n==0) return;
        System.out.println(n);
        printNumber(n-1);
    }
    private int fibonacciNo(int n){
        if(n <2 ) return n;
        return fibonacciNo(n-1) + fibonacciNo(n-2); // tail recursion this is called, when the last line is called.
    }
    private int binarySearch(int[] nums, int target, int left, int right){
        if(left > right) return -1;
        int mid = left + right-left/2;
        if(nums[mid] == target)return mid;
        if(nums[mid] > target)
            return binarySearch(nums,target,left,mid-1);
        return binarySearch(nums,target,mid+1,right);
    }
}
