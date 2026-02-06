package Graph;

import java.util.*;

public class BipartiteGraph {
    boolean bipartiteGraphWithBFS(int n, List<List<Integer>> adj ){
//        int n = grid.length;

        int[] color = new int[n];
        Arrays.fill(color,-1);
        for(int i=0;i<n;i++){
            if(color[i] == -1){
                if(!checkBfs(i,adj, color))
                    return false;
            }
        }
        return true;
    }
    boolean checkBfs(int start,List<List<Integer>> adj, int[] color){
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        color[start] = 0;
        while (!q.isEmpty()){
            int node=q.poll();
            for(int i : adj.get(node)){
                if(color[i] == -1){
                    color[i] = 1 - color[node];
                    q.offer(i);
                } else if(color[i] == color[node]){
                        return false;
                }
            }
        }
        return true;
    }
    boolean bipartiteGraphWithDFS(int n, List<List<Integer>> adj ){
        int[] color = new int[n];
        Arrays.fill(color,-1);
        for(int i=0;i<n;i++){
            if(color[i] == -1){
                if(!checkDfs(i,0,color,adj)) return false;
            }
        }
        return true;
    }
    boolean checkDfs(int node, int col, int[] color, List<List<Integer>> adj){
        color[node] = col;
        for (int it:adj.get(node)){
            if(color[it] == -1)
                checkDfs(it,1-col,color,adj);
            else if(color[it] == col)
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        BipartiteGraph g = new BipartiteGraph();
        int[][] grid =  {
                {0, 1},
                {1, 2},
//                {0, 0, 1, 1}
        };
        int n = 3;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int[] edge : grid) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]); // For undirected graphs
        }
        System.out.println(
            g.bipartiteGraphWithDFS(n,adj)
        );
    }
}
