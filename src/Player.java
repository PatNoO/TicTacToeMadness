public class Player {

    private String playerName;
    private int points;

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
