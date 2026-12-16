package menu;

import java.util.Scanner;
import logic.InputHelper;
import logic.Quest;
import logic.QuestList;
import logic.Shop;
import logic.Typewriter;
import player.UserPlayer;

// starts the game and shows the main menu until the player quits, loses or wins
public class Menu {

    // every quest in the order they are played, the player's quest progress picks which one runs next
    private static final Quest[] QUESTS = { new SaveTheDog(), new SaveTheForest(), new SaveTheCastle(), new DragonFight() };

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        UserPlayer player = new UserPlayer();
        int menuChoice;
        boolean menuIsRunning = true;

        Typewriter.type("Welcome to the City of Willow");
        Typewriter.type("What will the people know you as");
        String playerName = InputHelper.getName(input);
        player.setPlayerName(playerName);
        Typewriter.type(playerName + "... its time to choose...");

        do {
            System.out.println("*********************************************");
            System.out.println("Health: " + player.getHealth() + " | Intelligence: " + player.getIntelligence()
                    + " | Strength: " + player.getStrength());
            System.out.println("You have " + player.getPoints() + " in reward points");
            System.out.println("press 1 to continue your quest");
            System.out.println("press 2 to list all quest options");
            System.out.println("press 3 to go the shop");
            System.out.println("press 0 to exit");
            System.out.println("*********************************************");

            // keeps asking until the player types a whole number
            while (!input.hasNextInt()) {
                System.out.println("Please choose a valid choice");
                input.next();
            }
            menuChoice = input.nextInt();
            input.nextLine();

            switch (menuChoice) {
                case 1:
                    continueQuest(player, input);
                    break;
                case 2:
                    QuestList.printQuests(QUESTS, player.getQuestProgress());
                    break;
                case 3:
                    Shop.open(player, input);
                    break;
                case 0:
                    Typewriter.type("Leaving the game");
                    menuIsRunning = false;
                    break;
                default:
                    System.out.println("Choose a valid option");
            }
        } while (menuIsRunning && player.getHealth() > 0 && !player.getGameCompleted());

        // the loop also stops if the player runs out of health in a fight
        if (player.getHealth() <= 0) {
            Typewriter.type("GAME OVER");
        }
    }

    // starts whichever quest the player is up to, every quest is started the same way because they all extend Quest
    static void continueQuest(UserPlayer player, Scanner input) {
        int progress = player.getQuestProgress();

        if (progress <= QUESTS.length) {
            QUESTS[progress - 1].start(player, input);

            // the pup quest leads straight into the forest without going back to the menu
            if (progress == 1) {
                QUESTS[1].start(player, input);
            }
        } else {
            Typewriter.type("You have finished every quest for now, check back soon...");
        }
    }
}
