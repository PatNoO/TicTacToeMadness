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
}
