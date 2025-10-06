import java.util.Random;

public class Upc extends Player {


    public Upc(String playerName, int points) {
        super(playerName, points);
    }

    public static int upcRandomChoice(){
        Random rand = new Random();
        return rand.nextInt(1,9);
    }

}
