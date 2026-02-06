package Graph;

import java.util.*;

public class TopologicalSorting {
    //    https://www.geeksforgeeks.org/problems/topological-sort/1
//    DFS - Method
    public ArrayList<Integer> topoSort(int V, int[][] edges) {
        // code here
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] it : edges) {
            adj.get(it[0]).add(it[1]);
        }
        int[] vis = new int[V];
        Stack<Integer> stk = new Stack<>();
        for (int i = 0; i < V; i++) {
            if (vis[i] == 0) {
                dfs(i, vis, adj, stk);
            }
        }
        ArrayList<Integer> result = new ArrayList<>();
        while (!stk.isEmpty()) {
            result.add(stk.pop());
        }
        return result;
    }

    void dfs(int node, int[] vis, List<List<Integer>> adj, Stack<Integer> stk) {
        vis[node] = 1;
        for (int it : adj.get(node)) {
            if (vis[it] == 0)
                dfs(it, vis, adj, stk);
        }
        stk.add(node);
    }

    //    BFS - Method
    public ArrayList<Integer> totoSortBFS(int V, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        for (int[] it : edges) {
            adj.get(it[0]).add(it[1]);
        }
        int[] inDegree = new int[V];

        for (int i = 0; i < V; i++) {
            for (int it : adj.get(i)) {
                inDegree[it]++;
            }
        }
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        ArrayList<Integer> result = new ArrayList<>();
//        System.out.println(Arrays.toString(vis));
        while (!queue.isEmpty()) {
            int currS = queue.size();
            while (currS > 0) {
                int front = queue.poll();
                result.add(front);
                for (int it : adj.get(front)) {
                    inDegree[it]--;
                    if (inDegree[it] == 0) {
                        queue.offer(it);
                    }
                }
                currS--;
            }

        }
        System.out.println(result);
        return result;
    }

    //    https://www.geeksforgeeks.org/problems/alien-dictionary/1
    public String findOrder(String[] words) {
        // code here
        int n = words.length;
        // Track unique characters
        boolean[] present = new boolean[26];
        for (String w : words) {
            for (char c : w.toCharArray()) {
                present[c - 'a'] = true;
            }
        }

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            adj.add(new ArrayList<>());
        }
        boolean found = false;
        for (int i = 0; i < n - 1; i++) {
            String s1 = words[i];
            String s2 = words[i + 1];
            int len = Math.min(s1.length(), s2.length());
            for (int pt = 0; pt < len; pt++) {
                if (s1.charAt(pt) != s2.charAt(pt)) {
                    adj.get(s1.charAt(pt) - 'a').add(s2.charAt(pt) - 'a');
                    found = true;
                    break;
                }
            }

            // Invalid case: prefix issue
            if (!found && s1.length() > s2.length()) {
                return "";
            }
        }
        List<Integer> topoSort = topoSort(adj.size(), adj, present);
        // cycle check

        // Count unique chars
        int count = 0;
        for (boolean b : present) if (b) count++;

        if (topoSort.size() < count) return "";
        StringBuilder result = new StringBuilder();
        for (int ch : topoSort) {
            result.append((char) (ch + (int) 'a'));
        }
        System.out.println(result);
        return result.toString();
    }
    public ArrayList<Integer> topoSort(int V, List<List<Integer>> adj, boolean[] present) {
        int[] indegree = new int[26];
        for (int i = 0; i < 26; i++) {
            for (int it : adj.get(i)) {
                indegree[it]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < 26; i++) {
            if (present[i] && indegree[i] == 0)
                q.offer(i);
        }
//            System.out.println(Arrays.toString(indegree));
        ArrayList<Integer> result = new ArrayList<>();
        while (!q.isEmpty()) {
            int front = q.poll();
            result.add(front);
            for (int it : adj.get(front)) {
                indegree[it]--;
                if (indegree[it] == 0)
                    q.offer(it);
            }
        }
//            System.out.println(result);
        return result;
    }

//    https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph/1
    class Pair{
        int edge;
        int wt;
        Pair(int e, int w){
            this.edge = e;
            this.wt = w;
        }
}
    public int[] shortestPath(int V, int E, int[][] edges) {
        // Code here
        int src=0;
        List<List<Pair>> adj = new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<Pair>());
        }
        for(int i=0;i<E;i++){
            adj.get(edges[i][0]).add(new Pair(edges[i][1],edges[i][2]));
        }
        int[] vis = new int[V];
        Stack<Integer> stk = new Stack<>();
        for(int i=0;i<V;i++){
            if(vis[i]==0)
                dfsTopo(i,adj,vis,stk);
        }
        int[] dis = new int[V];
        Arrays.fill(dis,Integer.MAX_VALUE);
            dis[src] = 0;
//            O(V + E)
        while (!stk.isEmpty()){
            int node = stk.peek();
            stk.pop();
            for(Pair it:adj.get(node)){
                if(dis[node] != Integer.MAX_VALUE && dis[it.edge] > (it.wt + dis[node]))
                    dis[it.edge] = it.wt + dis[node];
            }
        }
        for(int i=0;i<V;i++){
            if(dis[i] == Integer.MAX_VALUE)
                dis[i]=-1;
        }
        System.out.println(Arrays.toString(dis));
        return dis;
    }
    void  dfsTopo(int node, List<List<Pair>> adj, int[] vis,Stack<Integer> stack){
            vis[node] =1;
            for(int i=0;i<adj.get(node).size();i++){
                int v = adj.get(node).get(i).edge;
                if(vis[v]==0)
                    dfsTopo(v,adj,vis,stack);
            }
            stack.add(node);
    }


    public static void main(String[] args) {
        TopologicalSorting topo = new TopologicalSorting();
        int V = 6;
        int[][] grid = {
                {1, 3},
                {2, 3},
                {4, 1},
                {4, 0},
                {5, 0},
                {5, 2}
        };
        int[][] edges = {
                {0, 2, 6},
                {0, 3, 7},
                {0, 4, 9},
                {0, 6, 8},
                {0, 7, 6},
                {1, 2, 6},
                {1, 3, 7},
                {1, 5, 10},
                {1, 6, 1},
                {1, 7, 4},
                {2, 3, 3},
                {2, 6, 10},
                {2, 8, 8},
                {2, 9, 10},
                {3, 5, 3},
                {3, 6, 10},
                {3, 7, 5},
                {5, 6, 9},
                {5, 7, 7},
                {6, 7, 7},
                {6, 8, 8},
                {6, 9, 8},
                {7, 9, 1},
                {8, 9, 6}
        };

        String[] words = {"baa", "abcd", "abca", "cab", "cad"};
//        topo.totoSortBFS(V,grid);
//        topo.findOrder(words);
        topo.shortestPath(10,24,edges);
    }
}
