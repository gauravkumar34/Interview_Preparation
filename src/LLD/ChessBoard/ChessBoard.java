package LLD.ChessBoard;

import LLD.ChessBoard.pieces.Piece;

import java.util.Scanner;

public class ChessBoard {
    private final Board board;
    private Player whitePlayer;
    private Player blackPlayer;
    private Player currentPlayer;
    ChessBoard(){
        board = new Board();
    }
    void setPlayerName(String whitePName, String blackPName){
        whitePlayer = new Player(whitePName,Color.WHITE);
        blackPlayer = new Player(blackPName,Color.BLACK);
        this.currentPlayer = whitePlayer;
    }
    void start(){
        while(!isGameOver()){
            Player player = currentPlayer;
            System.out.println(player.getName() + "'s turn.");
            Move move = getPlayerMove(player);

            try{
                board.movePiece(move);
            } catch (InvalidMoveException e){
                System.out.println(e.getMessage());
                System.out.println("TRY AGAIN!");
                continue;
            }
            switchTurn();
        }
        displayResult();
    }
    void switchTurn(){
        currentPlayer = currentPlayer == whitePlayer ? blackPlayer : whitePlayer;
    }
    boolean isGameOver(){
        return board.isCheckmate(whitePlayer.getColor())
                || board.isCheckmate(blackPlayer.getColor())
                || board.isStalemate(whitePlayer.getColor())
                || board.isStalemate(blackPlayer.getColor());
    }
    Move getPlayerMove(Player player){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter source row: ");
        int srcRow = scanner.nextInt();
        System.out.println("Enter source col: ");
        int srcCol = scanner.nextInt();
        System.out.println("Enter destination row: ");
        int destRow =  scanner.nextInt();
        System.out.println("Enter destination col: ");
        int destCol = scanner.nextInt();

        Piece piece = board.getPiece(srcRow,srcCol);

        if(piece == null || piece.getColor() != player.getColor()){
            throw new IllegalArgumentException("Invalid piece selection");
        }
        return new Move(board.getCell(srcRow,srcCol), board.getCell(destRow,destCol));
    }
    void displayResult(){
        if(board.isCheckmate(Color.WHITE)){
            System.out.println("Black wins by checkmate!");
        } else if(board.isCheckmate(Color.BLACK)){
            System.out.println("White wins by checkmate!");
        } else if(board.isStalemate(Color.WHITE) || board.isStalemate(Color.BLACK)){
            System.out.println("The game ends in a stalemate!");
        }
    }
}
