import java.util.Random;

public class Cpu extends Player {


    public Cpu(String playerName, int points) {
        super(playerName, points);
    }

    /// Creates a cpu random choice between 1 - 9 and the returns a number
    public static int cpuRandomChoice() {
        Random rand = new Random();
        return rand.nextInt(1, 9);
    }

}
