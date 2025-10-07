import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    public void Game(){
        playGame();
    }


    public void playGame() {

        while(true){
            Player playerX = new Player("",0);
            Player playerO = new Player("",0);
            Player upc = new Upc("",0);

            System.out.println("Welcome to TicTacToe Madness");
            System.out.println("Press 1 : to play against computer");
            System.out.println("Press 2 : to play 1 vs 1 ");
            System.out.println("Press 3 : to exit the game");
            int userChoice = InputHandler.getInt();


            switch (userChoice) {
                case 1:System.out.println("Enter name for player X");
                    playerX.setPlayerName(InputHandler.getString());
                    playerO.setPlayerName(playerX.getPlayerName() + " EvilTwin");
                    upc = playerO;
                    break;
                case 2:System.out.println("Enter your player names");
                    System.out.println("Player X ");
                    playerX.setPlayerName(InputHandler.getString());
                    System.out.println("Player O ");
                    playerO.setPlayerName(InputHandler.getString());
                    break;
                case 3:
                    return;
                default:System.out.println("Invalid choice");
            }

            placeMark(playerX,playerO,upc);
        }

    }


    public static void placeMark( Player playerX, Player playerO, Player upc) {

        int keepCount = 0;
        char [][] board = CreateBoard.creatingBoard();
        Player currentPlayer = randomStartPlayer(playerX, playerO);

        System.out.println("Let's play TicTocToe Madness !! ");
        char mark = ' ';

        while (true) {
            CreateBoard.print(board);
            System.out.println(currentPlayer.getPlayerName() + " Choose a number between 1-9");
            System.out.println(currentPlayer.getPlayerName() + " Type in 10 if you want to return to the home meny");
            if (currentPlayer.equals(playerX)) {
                mark = 'X';
            } else if (currentPlayer.equals(playerO)) {
                mark = 'O';
            }

            int chosenPosition ;

            if (currentPlayer == upc) {
                chosenPosition = Upc.upcRandomChoice();
            }else {
                chosenPosition = InputHandler.getInt();
            }

            int row = (chosenPosition - 1 ) / 3;
            int col = (chosenPosition - 1 ) % 3;

            if (chosenPosition == 10) {
                return;
            }else if (chosenPosition < 1 || chosenPosition > 9) {
                System.out.println("Hey !! I Told you a number between 1 and 9..");
                continue;
            }
            if (!checkPlaceMark(board, row, col, mark)) {
                continue;
            }

            // byter plats på spelarna så det blir varannan gång
            if (currentPlayer.equals(playerX)) {
                currentPlayer = playerO;
            }else if (currentPlayer.equals(playerO)) {
                currentPlayer = playerX;
            }

            keepCount++;
            boolean newGame = checkWinner(board, playerX, playerO,keepCount);
            if (newGame) {
                board = CreateBoard.creatingBoard();
                System.out.println("New Game, Good Luck!");
                keepCount = 0;
                System.out.println("Player X : " + playerX.getPlayerName() + " Wins :" + playerX.getPoints());
                System.out.println("Player O : " + playerO.getPlayerName() + " Wins :" + playerO.getPoints());
            }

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

    public static boolean checkWinner (char[][] board, Player playerX, Player playerO, int keepCount) {

        if (board[0][0] == 'X' && board[0][1] == 'X' && board[0][2] == 'X') {
            System.out.println("Winner is : " + playerX.getPlayerName());
            playerX.setPoints(playerX.getPoints() + 1);
            return true;

        } else if (board[1][0] == 'X' && board[1][1] == 'X' && board[1][2] == 'X') {
            System.out.println("Winner is : " + playerX.getPlayerName());
            playerX.setPoints(playerX.getPoints() + 1);
            return true;

        }else if (board[2][0] == 'X' && board[2][1] == 'X' && board[2][2] == 'X'){
            System.out.println("Winner is : " + playerX.getPlayerName());
            playerX.setPoints(playerX.getPoints() + 1);
            return true;

        } else if (board[0][0] == 'X' && board[1][1] == 'X' && board[2][2] == 'X') {
            System.out.println("Winner is : " + playerX.getPlayerName());
            playerX.setPoints(playerX.getPoints() + 1);
            return true;

        } else if (board[2][0] == 'X' && board[1][1] == 'X' && board[0][2] == 'X') {
            System.out.println("Winner is : " + playerX.getPlayerName());
            playerX.setPoints(playerX.getPoints() + 1);
            return true;

        } else if (board[0][1] == 'X' && board[1][1] == 'X' && board[2][1] == 'X') {
            System.out.println("Winner is : " + playerX.getPlayerName());
            playerX.setPoints(playerX.getPoints() + 1);
            return true;
        }
        if (board[0][0] == 'O' && board[0][1] == 'O' && board[0][2] == 'O'){
            System.out.println("Winner is : " + playerO.getPlayerName());
            playerO.setPoints(playerO.getPoints() + 1);
            return true;

        } else if (board[1][0] == 'O' && board[1][1] == 'O' && board[1][2] == 'O') {
            System.out.println("Winner is : " + playerO.getPlayerName());
            playerO.setPoints(playerO.getPoints() + 1);
            return true;

        }else if (board[2][0] == 'O' && board[2][1] == 'O' && board[2][2] == 'O'){
            System.out.println("Winner is : " + playerO.getPlayerName());
            playerO.setPoints(playerO.getPoints() + 1);
            return true;

        }else if (board[0][0] == 'O' && board[1][1] == 'O' && board[2][2] == 'O') {
            System.out.println("Winner is : " + playerO.getPlayerName());
            playerO.setPoints(playerO.getPoints() + 1);
            return true;

        } else if (board[2][0] == 'O' && board[1][1] == 'O' && board[0][2] == 'O') {
            System.out.println("Winner is : " + playerO.getPlayerName());
            playerO.setPoints(playerO.getPoints() + 1);
            return true;

        }else if (board[0][1] == 'O' && board[1][1] == 'O' && board[2][1] == 'O') {
            System.out.println("Winner is : " + playerO.getPlayerName());
            playerO.setPoints(playerO.getPoints() + 1);
            return true;
        }

        if (keepCount == 9){
            System.out.println("No Winner ! It's a tie ...");
            return true;
        }

        return false;
    }


    public static Player randomStartPlayer (Player playerX, Player playerO) {

        Random rand = new Random();

        Player currentPlayer;
        Player otherPlayer;

        // om random är true så börjar player 1
        if(rand.nextBoolean()){
            currentPlayer = playerX;
            otherPlayer = playerO;
            //om random är false börjar player 2
        } else {
            currentPlayer = playerO;
            otherPlayer = playerX;
        }

        return currentPlayer;
    }

}
