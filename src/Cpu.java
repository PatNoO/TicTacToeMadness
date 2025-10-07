import java.util.Random;

public class Cpu extends Player {


    public Cpu(String playerName, int points) {
        super(playerName, points);
    }

    public static int cpuRandomChoice(){
        Random rand = new Random();
        return rand.nextInt(1,9);
    }

}
