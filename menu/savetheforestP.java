import java.util.Scanner;

public class savetheforestP {

    public static void start(userPlayer player, Scanner input) {
        System.out.println("You have chosen to talk to the wolves...");

        enemy forestEnemy = new enemy(50, 10, 5);
//start negotiation or fight
        System.out.println("What do you say?");
        System.out.println("1. Don't you live in the forest? You will just end up burning your home down");
        System.out.println("2. you dont really think this will work for you will it? ");

        String choice = getChoice(input);

        if (choice.equals("1")) {
            if (player.getIntelligence() >= 10) {
                System.out.println("You explain in extreme, long detail the risks and morals of the forest, eventually you bore the wolves enough they just give up and decide its not worth it");
                negotiationWon(player, input);
            } else {
                System.out.println("Choose:");
                System.out.println("1. uh.. please dont?");
                System.out.println("2. Once you start the fire, you won't be able to control how fast it spreads.");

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

    // add points for both negotiation 
    public static void negotiationWon(userPlayer player, Scanner input) {
        player.changeIntelligence(10);
        player.earnPoints(10);
        player.setQuestProgress(3);
        System.out.println("You leave the forest and see a small stall selling wares");
    }
}