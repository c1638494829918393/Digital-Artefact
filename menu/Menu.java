package menu;

import java.util.Scanner;
import logic.Typewriter;
import logic.QuestList;
import logic.Shop;
import player.UserPlayer;

public class Menu {

    public static void main(String[] args) {
        // variables for the player
        Scanner input = new Scanner(System.in);
        UserPlayer player = new UserPlayer();

        // variables for quest management
        String playerName;
        int menuChoice;
        boolean menuisrunning = true;

        Typewriter.type("Welcome to the City of Willow");
        Typewriter.type("What will the people know you as");
        playerName = input.nextLine();
        player.setPlayerName(playerName);
        Typewriter.type(playerName + "... its time to choose...");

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
                    QuestList.printQuests(player.getQuestProgress());
                    break;
                case 3:
                    Shop.open(player, input);
                    break;
                case 0:
                    Typewriter.type("Leaving the game");
                    menuisrunning = false;
                    break;
                default:
                    System.out.println("Choose a valid option");
            }
        } while (menuisrunning && player.getHealth() > 0 && !player.getGameCompleted());

        // the loop also stops if the player runs out of health in a fight
        if (player.getHealth() <= 0) {
            Typewriter.type("GAME OVER");
        }

        // testing points varibles have updated and or changed
        // System.out.println("luck is " + luck);
        // System.out.println("points are " + player.getPoints());
        // System.out.println("Health is " + player.getHealth());
        // System.out.println("intelligence is " + player.getIntelligence());

    }

    // menu options link to methods
    // continues players progress
    static void continueQuest(UserPlayer player, Scanner input) {
        switch (player.getQuestProgress()) {
            case 1:
                SaveTheDog.start(player, input);
                break;
            case 2:
                SaveTheForest.start(player, input);
                break;
            case 3:
                SaveTheCastle.start(player, input);
                break;
            case 4:
                DragonFight.start(player, input);
                break;

            default:
                Typewriter.type("You have finished every quest for now, check back soon...");
        }
    }

}
