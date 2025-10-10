import java.util.ArrayList;
import java.util.Random;

public class Cpu extends Player {

    private String difficulty;

    public Cpu(String playerName, int points, String difficulty) {
        super(playerName, points);
        this.difficulty = difficulty;
    }

    /// todo This random doesn't pick position 9 that means the loop never ends if the last box left for the cpu is position 9
    /// todo mabey it is the same with 1 ? look this up when returns
    /// Creates a cpu random choice between 1 - 9 and then returns chosenPosition if the box is not occupied
    public static int randomMove(char[][] board) {
        Random rand = new Random();
        int chosenPosition;
        // This loop will continue until if statement returns chosenPosition
        while (true) {
            // Picks a random number and needs + 1 to reach the last number
            chosenPosition = rand.nextInt(0, 9) +1;

            int row = (chosenPosition - 1) / 3;
            int col = (chosenPosition - 1) % 3;
            // Checks if the box on the board is occupied or not, if it's not occupied it returns cpu's random chosenPosition
            if (board[row][col] == ' ') {
                //InputHandler.getInt();
                ArrayList<Integer> ListOfAllChoices = new ArrayList<>();
                ListOfAllChoices.add(chosenPosition);
//                return chosenPosition;
                for (int rndNr : ListOfAllChoices) {
                    System.out.println(rndNr);
                    if (ListOfAllChoices.contains(1)) {
                        System.out.println("Here is nr " + rndNr);
                    }else if (ListOfAllChoices.contains(9)) {
                        System.out.println("Here is nr " + rndNr);
                    }
                }

            }
        }
    }

    /// Chooses which move the CPU makes depending on the difficulty the player selected
    public static int makeMove(char[][] board, Player cpu) {

        int chosenPosition;
        // Check if the player is an instance of Cpu
        if (cpu instanceof Cpu) {
            // Use a switch expression to choose the move logic based on difficulty
            switch (((Cpu) cpu).getDifficulty()) {
                case "easy" -> {
                    chosenPosition = randomMove(board);
                    return chosenPosition;
                }
                case "medium" -> {
                    chosenPosition = mediumDifficultMove(board);
                    return chosenPosition;
                }
                case "hard" -> {
                    chosenPosition = hardDifficultMove(board);
                    return chosenPosition;
                }
            }
        }
        // failsafe : If not a Cpu or if difficulty is not working, make a random move
        return randomMove(board);
    }

    /// If the Difficulty is set to medium cpu will check if the next move can be a win move otherwise it returns a random choice
    public static int mediumDifficultMove(char[][] board) {
        // Creates an int winMove to return as chosenPosition if the move simulated move lead to a win
        int winMove = checkPossibleWinMove(board, 'O');
        if (winMove != 13) {
            return winMove;
        }
        // If the simulated move didn't lead to a win it returns a random chosenPosition
        return randomMove(board);
    }

    /// Simulates a real play move to se if the move can lead to a win if nor return 13 ( 13 is just a random nr)
    /// Simulates a real play move to se if the move can lead to a block the player from a win if nor return 13 ( 13 is just a random nr)
    public static int hardDifficultMove(char[][] board) {

        // Creates an int winMove to return as chosenPosition if the simulated move lead to a win
        int winMove = checkPossibleWinMove(board, 'O');
        if (winMove != 13) {
            return winMove;
        }
        // If cpu doesn't find win move
        // Creates an int blockMove to return as chosenPosition if the simulated move lead to blocking the Player
        int blockMove = checkPossibleWinMove(board, 'X');
        if (blockMove != 13) {
            return blockMove;
        }
        // If the simulated move didn't lead to a win it returns a random chosenPosition
        return randomMove(board);

    }

    /// Simulates a real play move to se if the move can lead to a win if nor return 13 ( 13 is just a random nr)
    public static int checkPossibleWinMove(char[][] board, char mark) {
        // for loop to go through the boards all 9 boxes from (1 - 9)
        for (int i = 1; i <= 9; i++) {
            int row = (i - 1) / 3;
            int col = (i - 1) % 3;
            // Checks if the boards box is not occupied and if so it puts a mark in that box
            // puts a temporary mark
            if (board[row][col] == ' ') {
                board[row][col] = mark;

                // If that move gives a win then it returns that choice
                // Clears the temporary mark
                if (checkWinMove(board, mark)) {
                    board[row][col] = ' ' ;
                    return i;
                }
                // Clears the temporary mark
                board[row][col] = ' ' ;
            }
        }
        // If there is no winning move return this int (13)
        return 13;
    }

    /// Simulates a board win combos and checks if the move leads to a win or not
    public static boolean checkWinMove(char[][] board, char mark) {
        char[][] PossibleWinCombo = CreateBoard.winCombos(board);
        // Checks if the mark set leads to a win then return true
        for (char[] combos : PossibleWinCombo) {
            if (combos[0] == mark && combos[1] == mark && combos[2] == mark) {
                return true;
            }
        }
        // If the mark set didn't lead to a win then return false
        return false;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
