package LLD.ChessBoard;

public class Move {
    final Cell start;
    final  Cell end;
    Move(Cell start, Cell end){
        this.start = start;
        this.end = end;
    }
    Cell getStart(){
        return start;
    }
    Cell getEnd(){
        return end;
    }
}
