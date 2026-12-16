package logic;

import java.util.Scanner;

// checks the players input
public class InputHelper {

    // asks again until 1 or 2
    public static String getChoice(Scanner input) {
        String choice = input.nextLine().trim();

        while (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Please choose 1 or 2.");
            choice = input.nextLine().trim();
        }

        return choice;
    }

    // asks again if the name is blank
    public static String getName(Scanner input) {
        String name = input.nextLine().trim();

        while (name.isEmpty()) {
            System.out.println("Please type a name.");
            name = input.nextLine().trim();
        }

        return name;
    }
}
