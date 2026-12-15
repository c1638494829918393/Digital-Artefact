import java.util.Scanner;

public class savetheforestP {

    public static void start(userPlayer player, Scanner input) {
        System.out.println("You have chosen to talk to the wolves...");

        enemy forestEnemy = new enemy(50, 10, 5);

        System.out.println("What do you say?");
        System.out.println("1. Don't you live in the forest? You will just end up burning your home down");
        System.out.println(
                "2. you wolves are so dumb maybe you should just burn the forest down and save the world from your genetics");

        String choice = input.nextLine().trim();

        if (choice.equals("1")) {
            if (player.getIntelligence() >= 10) {
                System.out.println("You convince the wolves immediately.");
                player.changeIntelligence(10);
                player.earnPoints(10);
                player.setQuestProgress(3);
                savetheCastle.start(player, input);
            } else {
                System.out.println("Your words aren't convincing enough. Choose another response:");
                System.out.println("1. Think about the environment. Aren't you environmentally conscious?");
                System.out.println("2. Once you start the fire, you won't be able to control how fast it spreads.");


                String response = input.nextLine().trim();
                int persuasionLayer = 0;

                // the loop stops after 2 rounds of explaining, otherwise pressing 1 would repeat forever
                while (response.equals("1") && persuasionLayer < 2) {
                
                    if (persuasionLayer == 0) {
                        System.out.println("You ask the wolves to think about the forest they call home.");
                        System.out.println("They pause, but ask how the fire would affect their pack.");
                    } else {
                        System.out.println("You explain that the fire could destroy their dens and food supply.");
                        System.out.println("The wolves begin to worry about losing their home.");
                    }
                    System.out.println("What do you say next?");
                    System.out.println("1. Keep explaining why the forest matters to them.");
                    System.out.println("2. Warn them that the fire could spread out of control.");
                    response = input.nextLine().trim();
                    persuasionLayer++;
                }

                    if (response.equals("1") || response.equals("2")) {
                    System.out.println("The wolves realize the fire could destroy their home.");
                    System.out.println(
                            "You successfully negotiate with the wolves, and they agree not to start the fire.");
                    player.changeIntelligence(10);
                    savetheCastle.start(player, input);
                } else {
                    System.out.println("Please choose 1 or 2.");
                }
            }
        } else if (choice.equals("2")) {
            saveTheForest.fight(player, input, player.getHealth(),
                    player.getIntelligence(), player.getStrength(), forestEnemy);
        } else {
            System.out.println("Please choose 1 or 2.");
        }
    }
}
