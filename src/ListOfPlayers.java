import java.util.ArrayList;
import java.util.Comparator;

public class ListOfPlayers {

    // A static list to store all Player objects
    static ArrayList<Player> players = new ArrayList<>();

    /// Prints the list of players sorted by their points in high to low
    public static void printList() {

        // Sort the players by their points, from highest to lowest
        players.sort(Comparator.comparingInt(Player::getPoints).reversed());
        System.out.println("High score List");
        // Loop through the sorted list and print each player's name and points
        for (Player p : players) {
            System.out.println(p.getPlayerName() + " Points : " + p.getPoints());
        }
    }

    /// This method checks if a player's name already exists in the list.
    /// If the name is not on the list, it sets the name for the given player.
    public static void checkListAndSetName(Player p) {
        // Create a boolean for control of loop
        boolean nameExists;
        do {
            // Asks the players name and creates a String and handels players input
            System.out.println("Enter your player name:");
            String playerName = InputHandler.getString();
            // Assume the name doesn't exist yet
            nameExists = false;
            // Loop through the list of players
            for (Player p1 : players) {
                // If the entered name matches an existing player's name
                if (p1.getPlayerName().equals(playerName)) {
                    System.out.println("Player name '" + playerName + "' is already taken. Try again.");
                    // Sets to true so the loop goes on
                    nameExists = true;
                    // No need to continue checking, break out of the loop
                    break;
                }
            }
            // If the name was not found in the list, set it for the player
            if (!nameExists) {
                p.setPlayerName(playerName);
            }
            // Repeat until a name is entered that doesn't exist on the list
        } while (nameExists);
    }
}
