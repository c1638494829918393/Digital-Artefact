import java.util.Scanner;
//import java.util.Random;
//import java.util.ArrayList;

public class menu {

    // inventory variables
    // ArrayList<String> Armour
    // array list - basic armour kit (wood sword, wood armour, copper sword)

    static int secretQuest = 60;
    static int currentQuest = 1;
    static int questTotal = 4;

    public static void main(String[] args) {
        // variables for the player
         Scanner input = new Scanner(System.in);
        userPlayer player = new userPlayer();

          // variables for quest management
         String playerName;
        // static int luck = (int) (Math.random() * 51);
        // static int points = 0;
        // static int Health = 100;

      
        int menuChoice;
        boolean menuisrunning = true;

        System.out.println("Welcome to the City of Willow");
        System.out.println("What will the people know you as");
        playerName = input.nextLine();
        System.out.println(playerName + "... its time to choose...");

        do {
            // context menu
            System.out.println("*********************************************");
            System.out.println("You have " + player.getPoints() + " in reward points");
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
// get the menu choice from the user
            menuChoice = input.nextInt();
            input.nextLine();
// switch statement to handle menu choices
            switch (menuChoice) {
                case 1:
                    firstQuest(player, input);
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

        // testing points varibles have updated and or changed
        //System.out.println("luck is " + luck);
        System.out.println("points are " + player.getPoints());
        System.out.println("Health is " + player.getHealth());
        System.out.println("intelligence is " + player.getIntelligence());

    }
//menu options link to methods
    static void firstQuest(userPlayer player, Scanner input) {
        System.out.println("Starting first Quest...");
        saveTheDog.start(player, input);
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
