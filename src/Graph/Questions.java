package Graph;

import java.util.*;

public class Questions {
//    https://leetcode.com/problems/number-of-provinces/
    public int findCircleNum(int[][] isConnected) {
        int V = isConnected.length;
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for(int i=0;i<V;i++){
            adjList.put(i,new ArrayList<>());
        }
        for(int i=0;i<V;i++){
            for(int j=0;j<V;j++){
                if(isConnected[i][j] == 1 && i!=j){
                    adjList.get(i).add(j);
                }
            }
        }
        int[] isVisited = new int[V];
        int provinces = 0;
        for(int i=0;i<V;i++){
            if(isVisited[i] == 0){
                dfsfindCircleNum(i,isVisited,adjList);
                provinces++;
            }
        }
        return provinces;
    }
    void dfsfindCircleNum(int node,int[] isVisited,Map<Integer, List<Integer>> adjList){
        isVisited[node] = 1;
        if(adjList.containsKey(node)){
            for(int neighbour:adjList.get(node)){
                if(isVisited[neighbour] == 0){
                    dfsfindCircleNum(neighbour,isVisited,adjList);
                }
            }
        }
    }

//    https://leetcode.com/problems/number-of-islands/
//    TC:- O(m*n) SC:- O(m*n)
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] isVisited = new int[m][n];
        int island=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] == '1' && isVisited[i][j]==0){
                    island++;
                    dfsNumIsLand(i,j,m,n,grid,isVisited);
                }
            }
        }
        return island;
    }
    void dfsNumIsLand(int i, int j, int m, int n, char[][] grid, int[][] isVisited){
        isVisited[i][j] = 1;
        int[] X = {-1,0,1,0};
        int[] Y = {0,1,0,-1};
        for(int k=0;k<4;k++){
            int nwX = i + X[k];
            int nwY = j + Y[k];
            if(nwX>=0 && nwX < m && nwY>=0 && nwY < n && grid[nwX][nwY] =='1' && isVisited[nwX][nwY] == 0){
                dfsNumIsLand(nwX,nwY,m,n,grid,isVisited);
            }
        }
    }

//    https://leetcode.com/problems/flood-fill/
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
    int m = image.length, n = image[0].length;
    int[][] result =image;
    int incol = image[sr][sc];

    dfsNumIsLand(sr,sc,m,n,incol,color,result,image);
    return result;
}
    void dfsNumIsLand(int i, int j, int m, int n,int incol,int color, int[][] result,int[][] image){
        result[i][j] =  color;
        int[] X = {-1,0,1,0};
        int[] Y = {0,1,0,-1};
        for(int k=0;k<4;k++){
            int nwX = i + X[k];
            int nwY = j + Y[k];
            if(nwX>=0 && nwX < m && nwY>=0 && nwY < n &&
                    image[nwX][nwY] == incol &&
                    result[nwX][nwY] != color){
                dfsNumIsLand(nwX,nwY,m,n,incol,color,result,image);
            }
        }
    }

//    https://leetcode.com/problems/rotting-oranges/description/
    public int orangesRotting(int[][] grid) {
//        BFS
        return 0;
    }
    class Node {
        int[] arr;
        int value;

        Node(int[] arr, int value) {
            this.arr = arr;
            this.value = value;
        }
    }
//    Number of Enclaves
    public int[][] nearest(int[][] grid) {
        // code here
        int m = grid.length;
        int n =grid[0].length;
        int[][] vis = new int[m][n];
        int[][] dis = new int[m][n];
        Queue<Node> q = new LinkedList<>();

        for(int i=0;i<m;i++){
            for(int j =0 ;j<n;j++){
                if(grid[i][j] == 0){
                    vis[i][j] = 1;
                    q.offer(new Node(new int[]{i,j},0));
                }
            }
        }
        int[] X = {-1,0,1,0};
        int[] Y = {0,1,0,-1};
        while(!q.isEmpty()){
            int size = q.size();
            while(size>0){
                Node front = q.poll();
                int[] coo = front.arr;
                int val = front.value;
                dis[coo[0]][coo[1]] = val;
//                    System.out.println(coo[0]);
                for(int k=0;k<4;k++){
                    int nx = coo[0] + X[k];
                    int ny = coo[1] + Y[k];
                    if(nx>=0 && nx<m && ny>=0 && ny<n && vis[nx][ny] == 0 && grid[nx][ny] == 1){
                        vis[nx][ny] = 1;
                        q.offer(new Node(new int[]{nx,ny}, dis[coo[0]][coo[1]]+1));
                    }
                }
                size--;
            }
        }
        return dis;
    }
//    https://www.geeksforgeeks.org/problems/number-of-distinct-islands/1
    int countDistinctIslands(int[][] grid) {
        // Your Code here
        int m = grid.length, n = grid[0].length;
        Set<List<String>> set = new HashSet<>();
        int[][] vis = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] == 1 && vis[i][j]==0){
                    List<String> lis = new ArrayList<>();
                    dfs(i,j,m,n,grid,vis,lis,i,j);
                    set.add(lis);
                }
            }
        }
        return set.size();
    }
    void dfs(int row, int col, int m, int n, int[][] grid, int[][] vis,
             List<String> lis, int rowo, int colo){
        vis[row][col] = 1;
        lis.add((row-rowo) + " "+(col-colo));
        int[] X = {-1,0,1,0};
        int[] Y = {0,1,0,-1};
        for(int k=0;k<4;k++){
            int nx = row + X[k];
            int ny = col + Y[k];
            if(nx>=0 && nx<m && ny>=0 && ny<n && vis[nx][ny]==0 && grid[nx][ny] ==1)
            {
                dfs(nx,ny,m,n,grid,vis,lis,rowo,colo);
            }
        }
    }

//    https://www.geeksforgeeks.org/dsa/find-the-smallest-binary-digit-multiple-of-given-number/
    String findSmallestBinaryDigitMultipleOfN(int n){
        Queue<String> q = new LinkedList<>();
        Set<String> set =  new HashSet<>();
        q.add("1");
        while(!q.isEmpty()){
            String node = q.poll();
            int rem = checkRem(node, n);
            if(rem == 0)
                return node;
            else if(!set.contains(node)){
                set.add(node);
                q.add(node + "0");
                q.add(node + "1");
            }
        }
        return "";
    }
    int checkRem(String rem, int n){
        int r=0;
        for(char i: rem.toCharArray()){
            r = r * 10 +  i-'0';
            r%=n;
        }
        return r;
    }
    public static void main(String[] args) {
        Questions q = new Questions();
        int[][] grid = {
                {0, 1, 1, 0},
                {1, 1, 0, 0},
                {0, 0, 1, 1}
        };

//        q.nearest(grid);
       String ans= q.findSmallestBinaryDigitMultipleOfN(17);
        System.out.println(ans);
    }
}
