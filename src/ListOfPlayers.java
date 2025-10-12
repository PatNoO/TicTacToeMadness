import java.util.ArrayList;
import java.util.Comparator;

public class ListOfPlayers {

    static ArrayList<Player> players = new ArrayList<>();

    public static void printList() {

        players.sort(Comparator.comparingInt(Player::getPoints).reversed());
        System.out.println("High score List");
        for (Player p : players) {
            System.out.println(p.getPlayerName() + " Points : " + p.getPoints());
        }
    }

    public static void checkListAndSetName(Player p) {
        boolean nameExists;
        do {

            System.out.println("Enter your player name:");
            String playerName = InputHandler.getString();

            nameExists = false;

            for (Player p1 : players) {
                if (p1.getPlayerName().equals(playerName)) {
                    System.out.println("Player name '" + playerName + "' is already taken. Try again.");
                    nameExists = true;
                    break;
                }
            }
            if (!nameExists) {
                p.setPlayerName(playerName);
            }
        } while (nameExists);
    }
}
