package Graphs;

import java.util.*;

public class AdjacencyList {
    static class Graph{
        private Map<Integer,ArrayList<Integer>> adjList;
        private int numOfNodes;
        Graph(int n){
            numOfNodes = n;
            adjList = new HashMap<>();

            // Initialize all nodes (1-based indexing)
            for (int i = 1; i <= numOfNodes; i++) {
                adjList.put(i, new ArrayList<>());
            }
        }

        void addEdge(int node1, int node2){
            adjList.get(node1).add(node2);
            adjList.get(node2).add(node1);
        }

        void printAdjList(){
            for(Map.Entry<Integer,ArrayList<Integer>> entry:adjList.entrySet()){
                System.out.print(entry.getKey() + " -> ");
                for(int node:entry.getValue()){
                    System.out.print(node + " ");
                }
                System.out.println();
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // Input number of nodes
        System.out.print("Enter number of nodes: ");
        int noOfNodes = sc.nextInt();
        Graph g = new Graph(noOfNodes);

        // Input number of edges
        System.out.print("Enter number of edges: ");
        int noOfEdges = sc.nextInt();

        // Input edges
        System.out.println("Enter edges (source destination):");
        for (int i = 0; i < noOfEdges; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            g.addEdge(src, dest);
        }

        // Print adjacency matrix
        g.printAdjList();

        sc.close();
//        node 6; edges 12
//        1 2
//        1 3
//        2 1
//        2 4
//        2 5
//        3 1
//        3 4
//        4 2
//        4 3
//        4 5
//        5 2
//        5 4
    }
}
