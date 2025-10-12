import java.util.ArrayList;

public class ListNameAndPoints {

    static ArrayList<Player> players = new ArrayList<>();

    public static void printList() {
        System.out.println("Highs core List");
        for (Player p : players) {
            System.out.println(p.getPlayerName() + " Points " + p.getPoints());
        }
    }
}
