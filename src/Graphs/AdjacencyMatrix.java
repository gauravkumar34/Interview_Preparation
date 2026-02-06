package Graphs;

import java.util.*;

public class AdjacencyMatrix {
    static class Graph{
        private int[][] adjMat;
        private int numOfNodes;
//      constructor
        Graph(int n){
            numOfNodes = n;
            adjMat = new int[n][n];
        }

        void addEdge(int node1, int node2){
            adjMat[node1][node1] = 1; // we add 1 in particular n,n = 1
            adjMat[node2][node1] = 1; // vice verse for undirected graph // if directed then no need to add vice-versa
        }
        // print graph
        void printAdjMatrix(){
            for(int i=0;i<numOfNodes;i++){
                for(int j=0;j<numOfNodes;j++){
                    System.out.print(adjMat[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
    public static void main(String[] args){
//        g.addEdge(1,2);
//        g.addEdge(1,3);
//        g.addEdge(2,1);
//        g.addEdge(2,4);
//        g.addEdge(2,5);
//        g.addEdge(3,1);
//        g.addEdge(3,4);
//        g.addEdge(4,2);
//        g.addEdge(4,3);
//        g.addEdge(4,5);
//        g.addEdge(5,2);
//        g.addEdge(5,4);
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
        g.printAdjMatrix();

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
