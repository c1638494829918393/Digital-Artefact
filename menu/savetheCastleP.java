import java.util.Scanner;

public class savetheCastleP {

    public static void start(userPlayer player, Scanner input) {
        System.out.println("You have chosen to talk to the wolves...");

        enemy castleEnemy = new enemy(60, 15, 5);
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
                System.out.println("2. Your friends have all left you.");

                String response = getChoice(input);

                if (response.equals("2")) {
                    System.out.println("the wolves stare back at you in what was at first disbelief.");
                    System.out.println(
                            "They realise the forest should be on fire by now, and that they have truly been left behind");
                    negotiationWon(player, input);
                } else {
                    System.out.println(
                            "Your cowardly words enrage the fighter wolves, they decide to finish off the work they started.");
                    savetheCastle.fight(player, input, player.getHealth(),
                            player.getIntelligence(), player.getStrength(), castleEnemy);
                }
            }
        } else {
            savetheCastle.fight(player, input, player.getHealth(),
                    player.getIntelligence(), player.getStrength(), castleEnemy);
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

    // rewards for talking
    public static void negotiationWon(userPlayer player, Scanner input) {
        player.changeIntelligence(10);
        player.earnPoints(10);
        player.setQuestProgress(4);
        System.out.println(
                "The lord has been alerted to the incoming attack, and has asked for reinforcements from the capital");
    }
}