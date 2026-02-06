package Graph;

import java.util.*;

public class DFS {
    public static class Graph{
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        int numOfNodes;
        Graph(int n){
            numOfNodes = n;
        }
        void addEdges(int node1, int node2){
            adjList.computeIfAbsent(node1,k ->new ArrayList<>()).add(node2);
            adjList.computeIfAbsent(node2,k->new ArrayList<>()).add(node1);
        }
        void dfsHelper(int node, ArrayList<Integer> dfs, int[] vis) {
            dfs.add(node);
            vis[node] = 1;

            for (int it : adjList.getOrDefault(node, Collections.emptyList())) {
                if (vis[it] == 0) {
                    dfsHelper(it, dfs, vis);
                }
            }
        }

        ArrayList<Integer> DFSTraversal(int source) {
            ArrayList<Integer> dfs = new ArrayList<>();
            int[] vis = new int[numOfNodes+1]; // 1-based
            dfsHelper(source, dfs, vis);
            return dfs;
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nodes = sc.nextInt();
        int edges = sc.nextInt();

        Graph g = new Graph(nodes);
        for(int i=0;i< edges;i++){
            int node1 = sc.nextInt();
            int node2 =sc.nextInt();
            g.addEdges(node1, node2);
        }
        ArrayList<Integer> dfsResult = g.DFSTraversal(1);
        System.out.println(dfsResult);
    }
}
