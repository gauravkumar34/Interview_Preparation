package Graph;

import java.util.*;

public class BFS {
    public static class Graph{
        Map<Integer, List<Integer>> adjList = new HashMap<>();

        int numOfNodes;
        Graph(int n){
            numOfNodes = n;
        }
        void addEdges(int node1, int node2){
            adjList.computeIfAbsent(node1, k -> new ArrayList<>()).add(node2);
            adjList.computeIfAbsent(node2, k -> new ArrayList<>()).add(node1);
        }
        ArrayList<Integer> BFSGraphTraversal(int source){
            ArrayList<Integer> bfs = new ArrayList<>();
            Queue<Integer> q = new LinkedList<>();
            int[] vis = new int[numOfNodes+1];
            vis[source] = 1;
            q.add(source);
            while (!q.isEmpty()){
                int node = q.poll();
                bfs.add(node);
                for (int it: adjList.getOrDefault(node, Collections.emptyList())){
                    if(vis[it] == 0){
                        vis[it] = 1;
                        q.offer(it);
                    }
                }
            }
            return bfs;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nodes = sc.nextInt();
        int edges = sc.nextInt();

        Graph G = new Graph(nodes);

        for (int i = 0; i < edges; i++) {
            int node1 = sc.nextInt();
            int node2 = sc.nextInt();
            G.addEdges(node1, node2);
        }
        ArrayList<Integer> bfsResult = G.BFSGraphTraversal(1);
        System.out.println(bfsResult);


    }
}
