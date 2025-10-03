import java.util.Scanner;

public class InputHandler {

    private static Scanner sc = new Scanner(System.in);

    public static String getString(){

        while (!sc.hasNextLine()){
            System.out.println("You did something sketchy... wrong input better luck next time");
            sc.nextLine();
        }
        return sc.nextLine();
    }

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
