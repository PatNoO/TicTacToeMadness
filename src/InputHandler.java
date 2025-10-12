import java.util.Scanner;

public class InputHandler {

    private static Scanner sc = new Scanner(System.in);

    /// Method only to handle difficulty inputs
    public static String getInputDifficulty() {

        String difficulty = sc.nextLine().toUpperCase();

        while (!difficulty.equals("EASY") && !difficulty.equals("MEDIUM") && !difficulty.equals("HARD")) {
            System.out.println("Wrong input, try again");
            difficulty = sc.nextLine().toUpperCase();
        }
        return difficulty;
    }

    /// takes inputs in and String and control the input from the player
    public static String getString() {

        while (!sc.hasNextLine()) {
            System.out.println("Wrong input, try again");
            sc.nextLine();
        }
        return sc.nextLine();
    }

    /// takes inputs in an int and control the input from the player
    public static int getInt() {

        while (!sc.hasNextInt()) {
            System.out.println("Wrong input, enter a number");
            sc.nextLine();
        }
        int returnValue = sc.nextInt();
        sc.nextLine();
        return returnValue;
    }

}
