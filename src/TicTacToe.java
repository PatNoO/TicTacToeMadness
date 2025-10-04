import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    public void Game(){
        playGame(CreateBoard.creatingBoard());
    }


    public void playGame(char [][] board) {
        Player player1 = new Player("");
        Player player2 = new Player("");

        CreateBoard.print(board);
        startMeny(player1, player2);
        System.out.println(player1.getPlayerName());
        System.out.println(player2.getPlayerName());


    }

    public void startMeny(Player player1, Player player2){
        System.out.println("Welcome to TicTacToe Madness");
        System.out.println("Press 1 : to play against computer");
        System.out.println("Press 2 : to play 1 vs 1 ");
        int userChoice = InputHandler.getInt();


        switch (userChoice) {
            case 1:System.out.println("Enter name for player X");
                player1.setPlayerName(InputHandler.getString());
                player2.setPlayerName(player1.getPlayerName() + " EvilTwin");
                break;
            case 2:System.out.println("Enter your player names");
                System.out.println("Player X ");
                player1.setPlayerName(InputHandler.getString());
                System.out.println("Player O ");
                player2.setPlayerName(InputHandler.getString());
                break;

            default:System.out.println("Invalid choice");
        }
    }

    public static boolean checkPlaceMark(char[][] board, int row, int col, char mark) {
        if (board[row][col] == 'X' || board[row][col] == 'O') {
            System.out.println("Rutan är upptagen. Försök igen.");
            return false;
        } else {
            board[row][col] = mark;
            return true;
        }

    }

    public static Player randomStartPlayer (Player player1, Player player2) {

        Random rand = new Random();

        Player currentPlayer;
        Player otherPlayer;

        // om random är true så börjar player 1
        if(rand.nextBoolean()){
            currentPlayer = player1;
            otherPlayer = player2;
            //om random är false börjar player 2
        } else {
            currentPlayer = player2;
            otherPlayer = player1;
        }

        return currentPlayer;
    }

}
