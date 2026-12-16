import java.util.Scanner;

public class savetheCastleP {

    public static void start(userPlayer player, Scanner input) {
        System.out.println("You have chosen to talk to the wolves...");

        enemy forestEnemy = new enemy(50, 10, 5);
// negotiation or fight
        System.out.println("What do you say?");
        System.out.println("1. Explain in great detail ");
        System.out.println("2. Your friends have already left, its just you.");

        String choice = getChoice(input);

        if (choice.equals("1")) {
            if (player.getIntelligence() >= 20) {
                System.out.println("The wolves are amazed at the detail and back off.  ");
                negotiationWon(player, input);
            } else {
                System.out.println("Choose:");
                System.out.println("1. uh.. please stop?");
                System.out.println("2. Your fri.");

                String response = getChoice(input);

                if (response.equals("2")) {
                    System.out.println("The wolves realize the fire could destroy their home.");
                    System.out.println("You successfully negotiate with the wolves, and they agree not to start the fire.");
                    negotiationWon(player, input);
                } else {
                    System.out.println("The wolves look at you in confusion, then laugh and pick up their weapons.");
                    saveTheForest.fight(player, input, player.getHealth(),
                            player.getIntelligence(), player.getStrength(), forestEnemy);
                }
            }
        } else {
            saveTheForest.fight(player, input, player.getHealth(),
                    player.getIntelligence(), player.getStrength(), forestEnemy);
        }
    }

    // keeps asking until the player types 1 or 2, then gives back their answer
    public static String getChoice(Scanner input) {
        String choice = input.nextLine().trim();

        while (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Please choose 1 or 2.");
            choice = input.nextLine().trim();
        }

        return choice;
    }

    // add points for both negotiation and fight win
    public static void negotiationWon(userPlayer player, Scanner input) {
        player.changeIntelligence(10);
        player.earnPoints(10);
        player.setQuestProgress(3);
        savetheCastle.start(player, input);
    }
}