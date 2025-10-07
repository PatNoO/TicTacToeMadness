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
