import java.util.Random;

public class Player {

    // Stores the player's name
    private String playerName;
    // Stores the player's number of wins
    private int points;

    // Constructor to initialize a player with a name and initial points
    public Player(String playerName, int points) {
        this.playerName = playerName;
        this.points = points;
    }

    /// Makes it so that it is random who will start the game
    public static Player randomStartPlayer(Player playerX, Player playerO) {
        Random rand = new Random();

        System.out.println(" ");
        System.out.println(playerX.getPlayerName() + " & " + playerO.getPlayerName() + " you will now be randomly selected... ");
        Player currentPlayer;
        Player otherPlayer;
        // If random is true player X starts
        if (rand.nextBoolean()) {
            currentPlayer = playerX;
            otherPlayer = playerO;
            //If random is false player O starts
        } else {
            currentPlayer = playerO;
            otherPlayer = playerX;
        }
        System.out.println(" ");
        System.out.println("The player who will start this TicTacToe Madness is " + currentPlayer.getPlayerName());
        System.out.println(" ");
        return currentPlayer;
    }


    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String player1Name) {
        this.playerName = player1Name;

    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}
