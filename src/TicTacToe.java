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

            // Display main menu options
            System.out.println(" ");
            System.out.println("Welcome to TicTacToe Madness");
            System.out.println("Press 1 : to play against computer");
            System.out.println("Press 2 : to play 1 vs 1 ");
            System.out.println("Press 3 : to view the high score list");
            System.out.println("Press 4 : to exit the game");
            // Get the user's menu selection
            int userChoice = InputHandler.getInt();

            switch (userChoice) {
                // Single player mode: ask for player name
                case 1:
                    System.out.println("Enter name for player X");
                    playerX.setPlayerName(InputHandler.getString());
                    // Assign playerO to new cpu and set cpu name
                    playerO = new Cpu(playerX.getPlayerName() + "'s EvilTwin", 0, "");
                    chooseDifficulty(playerO);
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
                    ListNameAndPoints.printList();
                    continue;
                    // Handle invalid menu input

                case 4:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
            // Start the game using the configured players
            playGame(playerX, playerO);
        }
    }

    /// Lets the player place its mark on the board and plays the game
    public static void playGame(Player playerX, Player playerO) {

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

            int chosenPosition = getChosenPosition(board, currentPlayer);

            // If the player enters the number 10 it will stop the current game reset and return to the home meny
            if (chosenPosition == 10) {
                ListNameAndPoints.players.add(playerX);
                ListNameAndPoints.players.add(playerO);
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

    /// Asks the Player which difficulty it wants to have then sets the difficulty level in Cpu Class
    public static void chooseDifficulty(Player cpu) {

        System.out.println("Choose a difficulty type");
        System.out.println("Easy - Medium - Hard");
        // Get Player input and convert it to lowercase for easier comparison
        String difficulty = InputHandler.getInputDifficulty().toLowerCase();
        // Checks if the Player is an instance of Cpu
        if (cpu instanceof Cpu cpuPlayer) {
            // Switch expression to handle different difficulty inputs
            // And set the difficulty Players choice
            switch (difficulty) {
                case "easy" -> {
                    cpuPlayer.setDifficulty("easy");
                    System.out.println("your choice is " + cpuPlayer.getDifficulty());
                }
                case "medium" -> {
                    cpuPlayer.setDifficulty("medium");
                    System.out.println("your choice is " + cpuPlayer.getDifficulty());
                }
                case "hard" -> {
                    cpuPlayer.setDifficulty("hard");
                    System.out.println("your choice is " + cpuPlayer.getDifficulty());
                }
                // Handle invalid difficulty input
                default -> System.out.println("Error, something is wrong");
            }
        }
    }

    /// // Checks if player is a cpu or not and then returns the input from the user or the cpu
    private static int getChosenPosition(char[][] board, Player currentPlayer) {

        if (currentPlayer instanceof Cpu) {
            return Cpu.makeMove(board, currentPlayer);
        }
        return InputHandler.getInt();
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
}
