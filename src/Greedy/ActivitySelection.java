// You are given n activities with their start and finish times. Select the maximum number of activities
// that can be performed by a single person, assuming that a person can only work on a single activity at a time.
// Input: start[] = {10, 12, 20}, finish[] = {20, 25, 30}
// Output: 0 2
// Explanation: A person can perform at most two activities. The maximum set of activities
// that can be executed is {0, 2} [ These are indexes in start[] and finish[] ]
package Greedy;
import java.util.ArrayList;
import java.util.Arrays;

public class ActivitySelection {
    static void avtivitySelections(int[] start, int[] finish){
        int n = start.length;
        int[][] jobs = new int[n][2];
        for(int i=0; i <n;i++){
            jobs[i]= new int[]{start[i],finish[i]};
        }
        // sort on finish time;
        ArrayList<Integer> result = new ArrayList<>();
        Arrays.sort(jobs,(a,b)->Integer.compare(a[1],b[1]));
        int j=0;
        int ans=1;
        result.add(j);
        for(int i=1; i < jobs.length;i++){
            if(jobs[j][1] <= jobs[i][0]){
                ans++;
                j = i;
                result.add(j);
            }
        }
        System.out.println(result.toString());
        // Convert ArrayList → int[]
//        int[] arr = result.stream().mapToInt(x -> x).toArray();
//        System.out.println();
//        return arr;
    }
    public static void main(String[] args) {
        int[] start =  {1, 3, 0, 5, 8, 5};
        int[] finish = {2, 4, 6, 7, 9, 9};
//        int[] start[] = {1, 3, 0, 5, 8, 5}; int[]finish[] = {2, 4, 6, 7, 9, 9};
        avtivitySelections(start, finish);
    }

}