package Stack;

import java.util.ArrayList;

public interface StackQues {
    ArrayList<Integer> nextLargerElement(int[] arr);

    ArrayList<Integer> prevLargerElement(int[] arr);

    ArrayList<Integer> prevSmallerElement(int[] arr);

    ArrayList<Integer> nextSmallerElement(int[] arr);

    //  imp -> https://leetcode.com/problems/online-stock-span/
    ArrayList<Integer> next(int[] price);

    //  v.v.imp ->  https://leetcode.com/problems/largest-rectangle-in-histogram/description/
    int largestRectangleArea(int[] heights);

    //  v.v.imp (AMAZON FAV ) ->  https://www.geeksforgeeks.org/problems/the-celebrity-problem/1
    public int celebrity(int mat[][]);
}
