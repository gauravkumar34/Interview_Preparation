package Greedy;
// Given the arrival and departure times of all trains that reach
// a railway station, the task is to find the minimum number of platforms
// required for the railway station so that no train waits. We are given two
// arrays that represent the arrival and departure times of trains that stop.
import java.util.Arrays;
import java.util.Map;

//    arr[] = {9:00, 9:40, 9:50, 11:00, 15:00, 18:00},
//    dep[] = {9:10, 12:00, 11:20, 11:30, 19:00, 20:00}
//Output: 3
//Explanation: There are at-most three trains at a time (time between 9:40 to 12:00)
public class MinimumNumberOfPlatforms {
    static int MinimumNumberOfPlatforms(int[] arr, int[] dep){
        Arrays.sort(arr);
        Arrays.sort(dep);
        int i=0,j=0, n=arr.length;
        int count=0;
        int max =0;
        while (i < n && j < n){
            if(arr[i] <= dep[j]){
                count++;
            max = Math.max(max,count);
                i++;
            }
            else if(dep[j] < arr[i]){
                count--;
                j++;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr = {900, 940, 950, 1100, 1500, 1800};
        int[] dep = {910, 1200, 1120, 1130, 1900, 2000};
        int result = MinimumNumberOfPlatforms(arr,dep);
        System.out.println(result);
    }
}
