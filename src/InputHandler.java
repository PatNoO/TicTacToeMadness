import java.util.Scanner;

public class InputHandler {

    private static Scanner sc = new Scanner(System.in);

    /// takes inputs in and String and control the input from the player
    public static String getString(){

        while (!sc.hasNextLine()){
            System.out.println("You did something sketchy... wrong input better luck next time");
            sc.nextLine();
        }
        return sc.nextLine();
    }

    /// takes inputs in an int and control the input from the player
    public static int getInt (){

        while (!sc.hasNextInt()){
            System.out.println("Wrong input dick for brains.. Enter a number");
            sc.nextLine();
        }
        int returnValue = sc.nextInt();
        sc.nextLine();
        return returnValue;
    }

}
