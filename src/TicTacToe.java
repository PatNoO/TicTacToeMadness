import java.util.Scanner;

public class TicTacToe {

    public void Game(){
        playGame(CreateBoard.creatingBoard());
    }


    public void playGame(char [][] board) {
        Player player1 = new Player("");
        Player player2 = new Player("");

        CreateBoard.print(board);


    }
}
