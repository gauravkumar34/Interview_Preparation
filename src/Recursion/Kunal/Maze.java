package Recursion.Kunal;

import java.util.ArrayList;

public class Maze {
    ArrayList<String> result;
    public ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        result = new ArrayList<>();
        findAMazeInFourDirectionObstacle(maze,new boolean[maze.length][maze[0].length],"",0,0);
        return result;

    }
    private void findAMazeInFourDirectionObstacle(int[][] maze, boolean[][] isVisited,String p, int r, int c){
        if(r == maze.length-1 && c ==  maze[0].length-1){
            // System.out.println(p);
            result.add(p);
            return;
        }
        if(maze[r][c] ==0 || isVisited[r][c]){
            return;
        }
        isVisited[r][c] = true;
        // move down within bound
        if(r+1 < maze.length )
            findAMazeInFourDirectionObstacle(maze,isVisited,p + "D",r+1,c);
        // move up within bound
        if(c>0)
            findAMazeInFourDirectionObstacle(maze,isVisited,p + "L",r,c-1);
        // move right within bound
        if (c+1 < maze[0].length )
            findAMazeInFourDirectionObstacle(maze,isVisited,p + "R",r,c+1);
        // move up within bound
        if(r>0)
            findAMazeInFourDirectionObstacle(maze,isVisited,p + "U",r-1,c);





        // move diagonal within bound
//        if( c+1 < maze[0].length && r+1 < maze.length )
//            findAMazeInFourDirectionObstacle(maze,isVisited,p + "Di ",r+1,c+1);
        isVisited[r][c] = false;
    }
}
