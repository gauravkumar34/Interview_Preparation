package Stack;
import java.util.*;
import java.util.Stack;

public class StackQuesImpl implements StackQues{
    @Override
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        for (int i=n-1; i>=0;i--){
//            if(stk.empty()) ans.add(-1);
//            else if(!stk.empty() && stk.peek()>arr[i]) ans.add(stk.peek());
//            else if(!stk.empty() && stk.peek()<=arr[i]){
//                while (!stk.empty() && stk.peek()<=arr[i]) {
//                    stk.pop();
//                }
//                if(stk.empty()) ans.add(-1);
//                else ans.add(stk.peek());
//            }
            while (!stk.empty() && stk.peek()<=arr[i]){
                stk.pop();
            }
            if(stk.empty()) ans.add(-1);
            else ans.add(stk.peek());
            stk.add(arr[i]);
        }
        Collections.reverse(ans);
        return ans;
    }

    @Override
    public ArrayList<Integer> prevLargerElement(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            while (!stk.empty() && stk.peek() <= arr[i]) {
                stk.pop();
            }
            if (stk.empty()) ans.add(-1);
            else ans.add(stk.peek());
            stk.add(arr[i]);
        }
        return ans;
    }

    @Override //left side
    public ArrayList<Integer> prevSmallerElement(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            while (!stk.empty() && stk.peek() >= arr[i]) {
                stk.pop();
            }
            if (stk.empty()) ans.add(-1);
            else ans.add(stk.peek());
            stk.add(arr[i]);
        }
        return ans;
    }

    @Override //right side
    public ArrayList<Integer> nextSmallerElement(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        for(int i = n-1;i>=0;i--){
            while (!stk.empty() && stk.peek()>=arr[i]){
                stk.pop();
            }
            if(stk.empty()) ans.add(-1);
            else ans.add(stk.peek());
            stk.add(arr[i]);
        }
        Collections.reverse(ans);
        return ans;
    }

    @Override
    public ArrayList<Integer> next(int[] price) {
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Pair> stk = new Stack<>();
        int n = price.length;
        for (int i=0; i<n;i++){
//            if(stk.empty()) ans.add(-1);
//            else if(!stk.empty() && stk.peek().key>price[i]) ans.add(stk.peek().value);
//            else if(!stk.empty() && stk.peek().key<=price[i]){
//                while (!stk.empty() && stk.peek().key<=price[i]) {
//                    stk.pop();
//                }
//                if(stk.empty()) ans.add(-1);
//                else ans.add(stk.peek().value);
//            }
            while (!stk.empty() && stk.peek().key<=price[i]){
                stk.pop();
            }
            if(stk.empty()) ans.add(-1);
            else ans.add(stk.peek().value);
            stk.add(new Pair(price[i],i));
        }
        ArrayList<Integer> result = new ArrayList<>();
        for (int i=0; i<price.length;i++){
            result.add( i - ans.get(i) );
        }
        return result;
    }

    @Override
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        ArrayList<Integer> nsl = leftSideIndex(heights); //left
        ArrayList<Integer> nsr = rightSideIndex(heights); // right
//        ArrayList<Integer> width = new ArrayList<>();

        int maxArea = Integer.MIN_VALUE;
//        for(int i=0;i<n;i++){
//            width.add(nsr.get(i) - nsl.get(i) -1);
//        }
        for (int i=0;i<n;i++){
            maxArea = Math.max(maxArea,(nsr.get(i) - nsl.get(i) -1)*heights[i]);
        }
        return maxArea;
    }
    public ArrayList<Integer> leftSideIndex(int[] arr){
        ArrayList<Integer> left = new ArrayList<>();
        Stack<Pair> stkL = new Stack<>();
        for (int i=0; i<arr.length;i++){
            while(!stkL.empty() && stkL.peek().key>=arr[i]){
                stkL.pop();
            }
            if(stkL.empty())  left.add(-1);
            else left.add(stkL.peek().value);
            stkL.add(new Pair(arr[i],i));
        }
        return left;
    }
    public ArrayList<Integer> rightSideIndex(int[] arr){
        ArrayList<Integer> right = new ArrayList<>();
        Stack<Pair> stkR = new Stack<>();
        for (int i=arr.length-1; i>=0;i--){
            while(!stkR.empty() && stkR.peek().key>=arr[i]){
                stkR.pop();
            }
            if(stkR.empty())  right.add(arr.length);
            else right.add(stkR.peek().value);
            stkR.add(new Pair(arr[i],i));
        }
        Collections.reverse(right);
        return right;
    }


    @Override
    public int celebrity(int[][] mat) {
        int n = mat.length;
        Stack<Integer> stk = new Stack<>();
        for (int i=0;i <n;i++){
            stk.add(i);
        }
        while (stk.size()>1){
            int n1 = stk.pop();
            int n2 = stk.pop();
            if (mat[n1][n2] == 0)
                stk.push(n1);
            else
                stk.push(n2);

        }
        for (int i=0;i<n;i++){
            if(i!= stk.peek() && (mat[i][stk.peek()] == 0 || mat[stk.peek()][i]==1))
                return -1;
        }
        return stk.peek();
    }

}
class Pair{

    int key;
    int value;

    public Pair(int key,int value){
        this.key = key;
        this.value = value;
    }

}
