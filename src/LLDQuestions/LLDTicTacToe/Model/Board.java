package LLDQuestions.LLDTicTacToe.Model;

public class Board {

    int size;
    public PlayingPiece[][] board;

    public Board(int size){
        this.size = size;
        this.board = new PlayingPiece[size][size];
    }

}
