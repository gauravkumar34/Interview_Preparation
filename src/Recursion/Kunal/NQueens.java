package Recursion.Kunal;

import java.util.ArrayList;
import java.util.List;

public class NQueens {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>>  list = new ArrayList<>();
        boolean[][] board = new boolean[n][n];
        _findAllNQueenPath(board, 0,list);
        return list;
    }
    void _findAllNQueenPath(boolean[][] board, int row, List<List<String>> list){
        if(row == board.length){
            List<String> ls = new ArrayList<>();
            list.add(drawBoard(board,ls));
            return;
        }
        int count = 0;
        for (int col=0; col<board.length;col++){
            if(isSafe(board,row,col)){
                board[row][col] = true;
                _findAllNQueenPath(board, row+1,list);
                board[row][col] = false;
            }
        }
        // return count;
    }

    private boolean isSafe(boolean[][] board,int row, int col) {
        // vertical
        for (int i =0; i < row;i++){
            if(board[i][col])
                return false;
        }
        // diagonal left
        int maxLeft = Math.min(row,col);
        for (int i=1; i<=maxLeft;i++){
            if(board[row-i][col-i])
                return false;
        }

        // diagonal right
        int maxRight = Math.min(row,board.length - col - 1);
        for (int i=1; i<=maxRight;i++){
            if(board[row-i][col+i])
                return false;
        }
        return true;
    }

    private List<String> drawBoard(boolean[][] board,List<String> ls) {
        for (boolean[] i:board){
            String word = "";
            for (boolean j : i){
                if(j){
                    word +='Q';
                } else{
                    word +='.';
                }
            }
            ls.add(word);
        }
        return ls;
    }
}
