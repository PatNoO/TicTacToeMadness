import java.util.Random;

public class Cpu extends Player {


    public Cpu(String playerName, int points) {
        super(playerName, points);
    }

    /// Creates a cpu random choice between 1 - 9 and then returns chosenPosition if the box is not occupied
    public static int cpuRandomChoice(char[][] board) {
        Random rand = new Random();
        int chosenPosition;
        // This loop will continue until if statement returns chosenPosition
        while (true) {
            chosenPosition = rand.nextInt(1, 9);

            int row = (chosenPosition - 1) / 3;
            int col = (chosenPosition - 1) % 3;
            // Checks if the box on the board is occupied or not, if it's not occupied it returns cpu's random chosenPosition
            if (board[row][col] != 'X' || board[row][col] != 'O') {
                return chosenPosition;
            }
        }
    }

}
