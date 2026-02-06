package LeetCode_Contest;

import java.util.HashSet;
import java.util.*;

public class weekly {
    // 472
    public int longestBalanced(int[] nums){
        int max = Integer.MIN_VALUE;
        for(int i=0; i< nums.length;i++){
            for(int j = i; j < nums.length;j++){
                Set<Integer> odd = new HashSet<>();
                Set<Integer> even = new HashSet<>();
                for (int k = i; k <= j; k++) {
                    if(nums[k] %2 == 0)
                        even.add(nums[k]);
                    else
                        odd.add(nums[k]);
                }
                if(even.size() == odd.size())
                    max = Math.max( max,j-i+1);
            }
        }
        System.out.println(max);
        return max == Integer.MAX_VALUE ? -1:max;
    }
    static int solve(List<List<Integer>>  grid){
        int m = grid.size();
        int n = grid.get(0).size();
        // bfs
        Queue<int[]> q = new LinkedList<>();
        int tto = 0;
        int ro=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid.get(i).get(j) != 0 ){
                    tto++;
                }
                if(grid.get(i).get(j) == 2){
                    // bfs q.push each rotten oranges corr
                    q.offer(new int[]{i,j});
                }
            }
        }
        // all four direction
        int[] X = {-1,0,1,0};
        int[] Y = {0,1,0,-1};
        int time=0;
        while(!q.isEmpty()){
            int currSize = q.size();
            ro += currSize;
            while(currSize>0){
                int[] front = q.poll();
                for(int k=0;k<4;k++){
                    int nx = front[0] + X[k];
                    int ny = front[1] + Y[k];
                    if(nx >= 0 && nx < m && ny >= 0 && ny < n && grid.get(nx).get(ny) == 1){
                        grid.get(nx).set(ny,2);
                        q.offer(new int[]{nx,ny});
                    }
                }
                currSize--;
            }
            if(currSize != 0)
                time++;
        }
        System.out.println(time);
        if(tto == ro)
            return time;
        return -1;
    }
    public static void main(String[] args) {
        weekly weekly = new weekly();
        List<List<Integer>> grid = new ArrayList<>();

        grid.add(Arrays.asList(2,1,1));
        grid.add(Arrays.asList(1,1,0));
        grid.add(Arrays.asList(0,1,1));
//        grid.add(Arrays.asList(0,0,0,1,1));
        solve(grid);
//        weekly.longestBalanced(new int[]{2,5,4,3});
    }
}
