package Graph;

import java.util.*;

public class DetectCycle {
//    https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1
    boolean detectCycleInDirectedGraph(List<List<Integer>> adj){
        int n = adj.size();
        int[] vis = new int[n];
        Arrays.fill(vis,0);
        int[] path =  new int[n];
        Arrays.fill(path,0);
        for(int i=0;i<n;i++){
            if(vis[i] == 0)
                if(detectCycleInDirectedGraphDFS(i,vis,path,adj) == true)
                        return true;
        }
        return false;
    }
    boolean detectCycleInDirectedGraphDFS(int node, int[] vis, int[] path, List<List<Integer>> adj){
        vis[node] = 1;
        path[node] = 1;
        for(int it: adj.get(node)){
            if(vis[it] == 0){
                if(detectCycleInDirectedGraphDFS(it,vis,path,adj) == true){
                    return true;
                }
            } else if(path[it] == 1)
                    return true;
        }
                path[node] = 0;
//        System.out.println(Arrays.toString(path));
        return false;
    }
//    using topological sorting
    boolean detectCycleInDirectedGraphBFS(int V, int[][] edges){
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<V;i++) adj.add(new ArrayList<>());
        for(int[] it:edges){
            adj.get(it[0]).add(it[1]);
        }
        int[] inDegree = new int[V];

        for(int i=0;i<V;i++){
            for (int it : adj.get(i)){
                inDegree[it]++;
            }
        }
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<V;i++){
            if(inDegree[i] == 0){
                queue.offer(i);
            }
        }
        ArrayList<Integer> result = new ArrayList<>();
//        System.out.println(Arrays.toString(vis));
        while (!queue.isEmpty()){
            int currS = queue.size();
//            while(currS >0){
                int front = queue.poll();
                result.add(front);
                for(int it: adj.get(front)){
                    inDegree[it]--;
                    if(inDegree[it] == 0){
                        queue.offer(it);
                    }
                }
//                currS--;
//            }

        }
//        System.out.println(result);
        return result.size() == V?false:true;
    }
//    https://www.geeksforgeeks.org/problems/eventual-safe-states/1
    public ArrayList<Integer> safeNodes(int V, int[][] edges) {
        // Code here
        ArrayList<Integer> result = new ArrayList<>();
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<V;i++)
            adj.add(new ArrayList<>());
        for(int[] it : edges){
            adj.get(it[0]).add(it[1]);
        }
        int[] vis = new int[V];
        int[] check = new int[V];
        int[] path = new int[V];
        for(int i = 0;i< V;i++){
            if(vis[i] == 0)
                safeNodesDFS(i,vis,path,check,adj);
        }
        System.out.println(Arrays.toString(path));
        for (int i=0;i<V;i++)
            if(check[i] ==1)
                result.add(i);
        return result;
    }
    boolean safeNodesDFS(int node, int[] vis, int[] path,int[] check, List<List<Integer>> adj){
        vis[node] =1;
        path[node]=1;
        check[node]=0;
        for(int it: adj.get(node)){
            if(vis[it] == 0)
               if( safeNodesDFS(it,vis,path,check,adj) == true){
                   return true;
               } else if(path[it] == 1)
                    return true;
        }
        check[node]=1;
        path[node]=0;
        return false;
    }
    public static void main(String[] args) {
        DetectCycle cycle = new DetectCycle();
        int[][] edges= {
                {1,2},
                {2,3},
                {3,2},
//                {4,5},
//                {5,6},
//                {3,7},
//                {7,5},
//                {5,6},
//                {8,2},
//                {8,9},
//                {9,10},
//                {10,8}
        };
        int V = 11;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] it : edges){
            adj.get(it[0]).add(it[1]);
        }
        System.out.println(
                cycle.safeNodes(4, edges)
        );
    }
}
