public class CreateBoard {

    public static char [] [] creatingBoard(){
        return new char[][]{

                {' ' ,' ' ,' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };
    }

    public static void print  (char[][] board){
        System.out.println();
        for (int i = 0; i < board.length; i++) {
            System.out.println(board[i][0] + " |" + board[i][1] + " |" + board[i][2]);
            if (i < 2 ) {
                System.out.println("--+--+--");
            }
        }
        System.out.println();
    }
}
