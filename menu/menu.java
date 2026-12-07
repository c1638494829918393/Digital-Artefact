import java.util.Scanner;
//import java.util.Random;
//import java.util.ArrayList;

public class menu {

    
    // variables for the player
    static Scanner input = new Scanner(System.in);
    static String playerName;
    static int luck = (int) (Math.random() * 51);
    static int points = 0;
    static int Health = 100;

    // variables for quest management
    static int secretQuest = 60;
    static int currentQuest = 1;
    static int questTotal = 4;

    //inventory variables
    //ArrayList<String> Armour
    // array list - basic armour kit (wood sword, wood armour, copper sword)

    public static void main(String[] args) {
        int menuChoice;
        boolean menuisrunning = true;

        System.out.println("Welcome to the City of Willow");
        System.out.println("What will the people know you as");
        playerName = input.nextLine();
        System.out.println(playerName + "... its time to choose...");

        do {
            // context menu
            System.out.println("*********************************************");
            System.out.println("You have " + points + " in reward points");
            System.out.println("press 1 to start the first quest");
            System.out.println("press 2 to list all quest options");
            System.out.println("press 3 to go the shop");
            System.out.println("press 4 to manage inventory");
            System.out.println("press 0 to exit");
            System.out.println("*********************************************");

            // choice validation
            while (!input.hasNextInt()) {
                System.out.println("Please choose a valid choice");
                input.next();
            }

            menuChoice = input.nextInt();
            input.nextLine();

            switch (menuChoice) {
                case 1:
                    firstQuest();
                    break;
                case 2:
                    questList();
                    break;
                case 3:
                    shop();
                    break;
                case 4:
                    inventory();
                    break;
                case 0:
                    System.out.println("Leaving the game");
                    menuisrunning = false;
                    break;
                default:
                    System.out.println("Choose a valid option");
            }
        } while (menuisrunning);

        // testing the luck varialbe has worked
        System.out.println("luck is " + luck);
        System.out.println("points are " + points);
        System.out.println("Health is " + Health);

    }

    static void firstQuest() {
        System.out.println("Starting first Quest...");
    }

    static void questList() {
        System.out.println("Listing quests");
    }

    static void shop() {
        System.out.println("Going to the shop");
    }

    static void inventory() {
        System.out.println("going to inventory management");
    }
}
