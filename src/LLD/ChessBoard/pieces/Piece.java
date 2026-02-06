package LLD.ChessBoard.pieces;

import LLD.ChessBoard.Board;
import LLD.ChessBoard.Cell;
import LLD.ChessBoard.Color;

public abstract class Piece {
    protected final Color color;
    public Piece(Color color){
        this.color = color;
    }
    public abstract boolean canMove(Board board, Cell from, Cell to);
    public Color getColor(){
        return color;
    }
}
