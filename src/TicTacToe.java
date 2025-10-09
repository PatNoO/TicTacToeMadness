import java.util.Random;

public class TicTacToe {

    public static void Game() {
        homeMeny();
    }

    /// Starts the game with a meny options and then handel Player och Players input and after that starts the real game
    public static void homeMeny() {
        // Infinite loop for the main game and menu – runs until the player chooses to exit
        while (true) {
            // Create new Player objects with default names and 0 points
            // Create a computer player
            Player playerX = new Player("", 0);
            Player playerO = new Player("", 0);
            Player cpu = new Cpu("", 0);

            // Display main menu options
            System.out.println(" ");
            System.out.println("Welcome to TicTacToe Madness");
            System.out.println("Press 1 : to play against computer");
            System.out.println("Press 2 : to play 1 vs 1 ");
            System.out.println("Press 3 : to exit the game");
            // Get the user's menu selection
            int userChoice = InputHandler.getInt();

            switch (userChoice) {
                // Single player mode: ask for player name
                case 1:
                    System.out.println("Enter name for player X");
                    playerX.setPlayerName(InputHandler.getString());
                    // Set cpu's name
                    playerO.setPlayerName(playerX.getPlayerName() + "'s EvilTwin");
                    // Assign the cpu player to playerO
                    cpu = playerO;
                    break;
                // Two-player mode: ask for both players names
                case 2:
                    System.out.println("Enter your player names");
                    System.out.println("Player X ");
                    playerX.setPlayerName(InputHandler.getString());
                    System.out.println("Player O ");
                    playerO.setPlayerName(InputHandler.getString());
                    break;
                // Exit the game
                case 3:
                    return;
                // Handle invalid menu input
                default:
                    System.out.println("Invalid choice");
            }
            // Start the game using the configured players
            playGame(playerX, playerO, cpu);
        }
    }

    /// Lets the player place its mark on the board and plays the game
    public static void playGame(Player playerX, Player playerO, Player cpu) {

        // creates an int keep count to se if it is a tie or not
        int keepCount = 0;
        // creates a char to set the mark on the board
        char mark = 0;
        // Creates a new board
        char[][] board = CreateBoard.playingBoard();
        // choose a random player to start
        Player currentPlayer = Player.randomStartPlayer(playerX, playerO);

        System.out.println("Let's play TicTocToe Madness !! ");


        // This loop will continue as lon as the player doesn't typ in the number 10 then they will return to the home meny
        while (true) {
            CreateBoard.print(board);
            System.out.println(currentPlayer.getPlayerName() + " Choose a number between 1 and 9");
            System.out.println("Enter 10 to return to the home meny");

            mark = getMark(playerX, playerO, currentPlayer, mark);

            int chosenPosition = getChosenPosition(cpu, currentPlayer);

            // If the player enters the number 10 it will stop the current game reset and return to the home meny
            if (chosenPosition == 10) {
                return;
            }
            // If it returns false it will skip the rest of the loop and then go back to the beginning of the loop
            if (!handleChosenPosition(board, chosenPosition, mark)) {
                continue;
            }
            // switch places with the players
            if (currentPlayer.equals(playerX)) {
                currentPlayer = playerO;
            } else if (currentPlayer.equals(playerO)) {
                currentPlayer = playerX;
            }
            keepCount++;
            // If the checkWinner method returns true it will start a new game, create a new clean board and set keepCount to 0
            if (CheckBoard.checkWinner(board, playerX, playerO, keepCount) && keepCount <= 9) {
                CheckBoard.newGame(board, playerX, playerO);
                keepCount = 0;
                board = CreateBoard.playingBoard();
            }
        }
    }

    /// sets the mark to eiter X or O depends on which player's turn it is and returns mark
    private static char getMark(Player playerX, Player playerO, Player currentPlayer, char mark) {
        if (currentPlayer.equals(playerX)) {
            mark = 'X' ;
        } else if (currentPlayer.equals(playerO)) {
            mark = 'O' ;
        }
        return mark;
    }

    /// // Checks if player is a cpu or not and then returns the input from the user or the cpu
    private static int getChosenPosition(Player cpu, Player currentPlayer) {
        int chosenPosition;

        if (currentPlayer == cpu) {
            chosenPosition = Cpu.cpuRandomChoice();
        } else {
            chosenPosition = InputHandler.getInt();
        }
        return chosenPosition;
    }

    /// Checks if the input from player is correct so the game can continue or not
    public static boolean handleChosenPosition(char[][] board, int chosenPosition, char mark) {
        // Convert the chosen position (1–9) to a row index (0–2) on the 3x3 board
        int row = (chosenPosition - 1) / 3;
        // Convert the chosen position (1–9) to a column index (0–2) on the 3x3 board
        int col = (chosenPosition - 1) % 3;

        // If the player enters a number outside 1-9 (and not 10), show a warning message and return false
        if (chosenPosition < 1 || chosenPosition > 9) {
            System.out.println("Wrong choice, try a number between 1 and 9 next time");
            return false;
        }
        // If the chosen position is already taken and it returns false
        return CheckBoard.checkPlaceMark(board, row, col, mark);
        //Returns true and the game will continue

    }

//    /// Checks if the selected box is occupied or not
//    public static boolean checkPlaceMark(char[][] board, int row, int col, char mark) {
//        // Check if the selected box is already occupied by an X or O
//        if (board[row][col] == 'X' || board[row][col] == 'O') {
//            System.out.println("This box is already occupied, try again");
//            return false;
//            // Place the player's mark (X or O) in the selected box
//        } else {
//            board[row][col] = mark;
//            return true;
//        }
//    }
//
//    /// Checks for winner
//    public static boolean checkWinner(char[][] board, Player playerX, Player playerO, int keepCount) {
//        // Create a new board containing all possible winning combinations (rows, columns, diagonals)
//        char[][] winCombos = CreateBoard.creatingWinCombos(board);
//
//        // Loop through each possible winning combination
//        for (char[] combos : winCombos) {
//            // Check if all 3 positions in the combination contain 'X' = Player X wins
//            if (combos[0] == 'X' && combos[1] == 'X' && combos[2] == 'X') {
//                announceWinner(playerX);
//                return true;
//                // Check if all 3 positions in the combination contain 'O' = Player O wins
//            } else if (combos[0] == 'O' && combos[1] == 'O' && combos[2] == 'O') {
//                announceWinner(playerO);
//                return true;
//            }
//        }
//        if (keepCount == 9) {
//            System.out.println(" ");
//            System.out.println("No Winner! It's a tie...");
//            return true;
//        }
//        // If no winning combination was found, return false
//        return false;
//    }
//
//    /// Starts a new game without returning to the home meny
//    public static void newGame(char[][] board, Player playerX, Player playerO) {
//        CreateBoard.print(board);
//        // Announces how many wins each player has
//        System.out.println("Player X : " + playerX.getPlayerName() + " Total wins :" + playerX.getPoints());
//        System.out.println("Player O : " + playerO.getPlayerName() + " Total wins :" + playerO.getPoints());
//        System.out.println(" ");
//        System.out.println("New Game, Good Luck!");
//
//
//    }
//
//    /// Announces the winner and adds a point to the winner
//    public static void announceWinner(Player player) {
//        System.out.println(" ");
//        System.out.println("Winner is " + player.getPlayerName() + "!");
//        player.setPoints(player.getPoints() + 1);
//    }

//    /// Makes it so that it is random who will start the game
//    public static Player randomStartPlayer(Player playerX, Player playerO) {
//        Random rand = new Random();
//
//        System.out.println(playerX.getPlayerName() + " & " + playerO.getPlayerName() + " you will now be random selected who will start the game ");
//        Player currentPlayer;
//        Player otherPlayer;
//        // If random is true player X starts
//        if (rand.nextBoolean()) {
//            currentPlayer = playerX;
//            otherPlayer = playerO;
//            //If random is false player O starts
//        } else {
//            currentPlayer = playerO;
//            otherPlayer = playerX;
//        }
//        System.out.println(" ");
//        System.out.println("The player who will start this TicTacToe Madness is " + currentPlayer.getPlayerName());
//        System.out.println(" ");
//        return currentPlayer;
//    }
}
