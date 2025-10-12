import java.util.ArrayList;
import java.util.Comparator;

public class ListNameAndPoints {

    static ArrayList<Player> players = new ArrayList<>();

    public static void printList() {
        players.sort(Comparator.comparingInt(Player::getPoints).reversed());
        System.out.println("High score List");
        for (Player p : players) {
            System.out.println(p.getPlayerName() + " Points : " + p.getPoints());
        }
    }
}
