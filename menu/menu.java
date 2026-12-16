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
        player.setPlayerName(playerName);
        System.out.println(playerName + "... its time to choose...");

        do {
            // context menu
            System.out.println("*********************************************");
            System.out.println("Health: " + player.getHealth() + " | Intelligence: " + player.getIntelligence()
                    + " | Strength: " + player.getStrength());
            System.out.println("You have " + player.getPoints() + " in reward points");
            System.out.println("press 1 to continue your quest");
            System.out.println("press 2 to list all quest options");
            System.out.println("press 3 to go the shop");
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
                    continueQuest(player, input);
                    break;
                case 2:
                    questList.printQuests(player.getQuestProgress());
                    break;
                case 3:
                    shop.open(player, input);
                    break;
                case 0:
                    System.out.println("Leaving the game");
                    menuisrunning = false;
                    break;
                default:
                    System.out.println("Choose a valid option");
            }
        } while (menuisrunning && player.getHealth() > 0);

        // the loop also stops if the player runs out of health in a fight
        if (player.getHealth() <= 0) {
            System.out.println("GAME OVER");
        }

        // testing points varibles have updated and or changed
        // System.out.println("luck is " + luck);
        // System.out.println("points are " + player.getPoints());
        // System.out.println("Health is " + player.getHealth());
        // System.out.println("intelligence is " + player.getIntelligence());

    }

    // menu options link to methods
    // continues players progress
    static void continueQuest(userPlayer player, Scanner input) {
        switch (player.getQuestProgress()) {
            case 1:
                saveTheDog.start(player, input);
                break;
            case 2:
                saveTheForest.start(player, input);
                break;
            case 3:
                savetheCastle.start(player, input);
                break;
            default:
                System.out.println("You have finished every quest for now, check back soon...");
        }
    }

    static void shop() {
        System.out.println("Going to the shop");
    }

}
