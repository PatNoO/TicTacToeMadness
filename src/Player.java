public class Player {

    private String player1Name;
    private int points;

    public Player(String playerName, int points) {
        this.player1Name = playerName;
        this.points = points;

    }

    public String getPlayerName() {
        return player1Name;
    }
    public void setPlayerName(String player1Name) {
        this.player1Name = player1Name;

    }
    public int getPoints() {
        return points;
    }
    public void setPoints(int points) {
        this.points = points;
    }
}
