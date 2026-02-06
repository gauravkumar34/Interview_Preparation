package LLD.ChessBoard;

import LLD.ChessBoard.pieces.*;

public class Board {
    private final Cell[][] board;
    public Board(){
        board = new Cell[8][8];

        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                board[i][j] = new Cell(i,j);
            }
        }
        setupBoard();
    }

    private void setupBoard(){
        // set Pawn
        for(int j=0;j<8;j++){
            board[1][j].setPiece(new Pawn(Color.WHITE));
            board[6][j].setPiece(new Pawn(Color.BLACK));
        }

        // set ROOK
        board[0][0].setPiece(new Rook(Color.WHITE));
        board[0][7].setPiece(new Rook(Color.WHITE));
        board[7][0].setPiece(new Rook(Color.BLACK));
        board[7][7].setPiece(new Rook(Color.BLACK));

        // set Bishop
        board[0][1].setPiece(new Bishop(Color.WHITE));
        board[0][6].setPiece(new Bishop(Color.WHITE));
        board[7][1].setPiece(new Bishop(Color.BLACK));
        board[7][6].setPiece(new Bishop(Color.BLACK));

        // set Knight
        board[0][2].setPiece(new Knight(Color.WHITE));
        board[0][5].setPiece(new Knight(Color.WHITE));
        board[7][2].setPiece(new Knight(Color.BLACK));
        board[7][5].setPiece(new Knight(Color.BLACK));

        // set King
        board[0][4].setPiece(new Knight(Color.WHITE));
        board[7][4].setPiece(new King(Color.BLACK));

        // set Queen
        board[0][3].setPiece(new King(Color.WHITE));
        board[7][3].setPiece(new Knight(Color.BLACK));

    }

    public synchronized boolean movePiece(Move move){
        Cell from = move.getStart(), to = move.getEnd();
        Piece piece = from.getPiece();
        if(piece == null || !piece.canMove(this,from,to)) return false;

        to.setPiece(piece);
        from.setPiece(null);
        return true;
    }
    public Cell getCell(int row, int col){
        return board[row][col];
    }
    public void setPiece(int row, int col,Piece piece){
        board[row][col].setPiece(piece);
    }
    public Piece getPiece(int row, int col){
        return board[row][col].getPiece();
    }
    public boolean isCheckmate(Color color) {
        // 1. If not in check → not checkmate
        if (!isInCheck(color)) {
            return false;
        }

        // 2. Try every possible move for every piece
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Cell from = board[row][col];
                Piece piece = from.getPiece();

                if (piece == null || piece.getColor() != color) continue;

                for (int r = 0; r < 8; r++) {
                    for (int c = 0; c < 8; c++) {
                        Cell to = board[r][c];

                        if (!piece.canMove(this, from, to)) continue;

                        // --- simulate move ---
                        Piece captured = to.getPiece();
                        to.setPiece(piece);
                        from.setPiece(null);

                        boolean stillInCheck = isInCheck(color);

                        // --- undo move ---
                        from.setPiece(piece);
                        to.setPiece(captured);

                        // If *any* move escapes check → not checkmate
                        if (!stillInCheck) {
                            return false;
                        }
                    }
                }
            }
        }

        // 3. No move escapes check
        return true;
    }

    private Cell findKing(Color color) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece p = board[row][col].getPiece();
                if (p instanceof King && p.getColor() == color) {
                    return board[row][col];
                }
            }
        }
        return null; // should never happen in a valid game
    }
    public boolean isInCheck(Color color) {
        Cell kingCell = findKing(color);
        Color enemy = (color == Color.WHITE) ? Color.BLACK : Color.WHITE;

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Cell cell = board[row][col];
                Piece piece = cell.getPiece();

                if (piece != null && piece.getColor() == enemy) {
                    if (piece.canMove(this, cell, kingCell)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }


    public boolean isStalemate(Color color) {
        // 1. If the king is in check, it's not stalemate
        if (isInCheck(color)) {
            return false;
        }

        // 2. Check if the player has any legal move
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Cell from = board[row][col];
                Piece piece = from.getPiece();

                if (piece == null || piece.getColor() != color) continue;

                for (int r = 0; r < 8; r++) {
                    for (int c = 0; c < 8; c++) {
                        Cell to = board[r][c];

                        if (!piece.canMove(this, from, to)) continue;

                        // simulate move
                        Piece captured = to.getPiece();
                        to.setPiece(piece);
                        from.setPiece(null);

                        boolean stillInCheck = isInCheck(color);

                        // undo move
                        from.setPiece(piece);
                        to.setPiece(captured);

                        // if any legal move exists → not stalemate
                        if (!stillInCheck) {
                            return false;
                        }
                    }
                }
            }
        }

        // 3. No legal moves and not in check
        return true;
    }


}
