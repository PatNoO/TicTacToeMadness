public class CreateBoard {

    /// Creating the original play board
    public static char[][] creatingBoard() {
        return new char[][]{

                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };
    }

    /// Creates the win board so we can check who wins
    public static char[][] creatingWinCombos(char[][] board) {
        return new char[][]{
                //Rows in the board
                {board[0][0], board[0][1], board[0][2]},
                {board[1][0], board[1][1], board[1][2]},
                {board[2][0], board[2][1], board[2][2]},
                //Columns in the board
                {board[0][0], board[1][0], board[2][0]},
                {board[0][1], board[1][1], board[2][1]},
                {board[0][2], board[1][2], board[2][2]},
                //Diagonally in the board
                {board[0][0], board[1][1], board[2][2]},
                {board[0][2], board[1][1], board[2][0]}
        };
    }

    /// prints out the board for the player
    public static void print(char[][] board) {
        System.out.println();
        for (int i = 0; i < board.length; i++) {
            System.out.println(board[i][0] + " |" + board[i][1] + " |" + board[i][2]);
            if (i < 2) {
                System.out.println("--+--+--");
            }
        }
        System.out.println();
    }
}
