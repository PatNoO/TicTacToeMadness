/// This Class checks the playing bord if the game can continue, or if a player won or not if so starts a new game
public class CheckBoard {

    /// Checks if the selected box is occupied or not
    public static boolean checkPlaceMark(char[][] board, int row, int col, char mark) {
        // Check if the selected box is already occupied by an X or O
        if (board[row][col] == 'X' || board[row][col] == 'O') {
            System.out.println("This box is already occupied, try again");
            return false;
            // Place the player's mark (X or O) in the selected box
        } else {
            board[row][col] = mark;
            return true;
        }
    }

    /// Checks for winner
    public static boolean checkWinner(char[][] board, Player playerX, Player playerO, int keepCount) {
        // Create a new board containing all possible winning combinations (rows, columns, diagonals)
        char[][] winCombos = CreateBoard.creatingWinCombos(board);

        // Loop through each possible winning combination
        for (char[] combos : winCombos) {
            // Check if all 3 positions in the combination contain 'X' = Player X wins
            if (combos[0] == 'X' && combos[1] == 'X' && combos[2] == 'X') {
                announceWinner(playerX);
                return true;
                // Check if all 3 positions in the combination contain 'O' = Player O wins
            } else if (combos[0] == 'O' && combos[1] == 'O' && combos[2] == 'O') {
                announceWinner(playerO);
                return true;
            }
        }
        if (keepCount == 9) {
            System.out.println(" ");
            System.out.println("No Winner! It's a tie...");
            return true;
        }
        // If no winning combination was found, return false
        return false;
    }

    /// Starts a new game without returning to the home meny
    public static void newGame(char[][] board, Player playerX, Player playerO) {
        CreateBoard.print(board);
        // Announces how many wins each player has
        System.out.println("Player X : " + playerX.getPlayerName() + " Total wins :" + playerX.getPoints());
        System.out.println("Player O : " + playerO.getPlayerName() + " Total wins :" + playerO.getPoints());
        System.out.println(" ");
        System.out.println("New Game, Good Luck!");


    }

    /// Announces the winner and adds a point to the winner
    public static void announceWinner(Player player) {
        System.out.println(" ");
        System.out.println("Winner is " + player.getPlayerName() + "!");
        player.setPoints(player.getPoints() + 1);
    }
}
