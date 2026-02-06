package LLD.ChessBoard.pieces;

import LLD.ChessBoard.Board;
import LLD.ChessBoard.Cell;
import LLD.ChessBoard.Color;

import java.util.Map;

public class Bishop extends Piece{

    public Bishop(Color color){
        super(color);
    }
    @Override
    public boolean canMove(Board board, Cell from, Cell to){
        int desRow = Math.abs(to.getRow() - from.getRow());
        int desCol = Math.abs(to.getCol() - from.getCol());
        return desCol == desRow;
    }
}
