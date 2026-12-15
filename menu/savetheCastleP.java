import java.util.Scanner;

public class savetheCastleP {

       public static void start(userPlayer player, Scanner input) {
        if (player.getIntelligence() >= 10) {
            System.out.println("You explain the danger clearly, and the wolves agree to stand down.");
        } else {
            System.out.println("The wolves are wary and need more convincing.");
            System.out.println("1. Explain that the forest is their home.");
            System.out.println("2. Warn that the fire could spread to the castle.");

            String argument = readChoice(input);
            if (argument.equals("1")) {
                System.out.println("The wolves admit they care about the forest, but remain uncertain.");
            } else {
                System.out.println("The wolves worry that the fire could endanger them too.");
            }

            System.out.println("Make one final argument:");
            System.out.println("1. Offer to help protect the forest.");
            System.out.println("2. Remind them the fire could destroy their dens.");
            readChoice(input);

            System.out.println("The wolves agree to stop the attack.");
        }

        // both ways of talking the wolves down end here, so the reward is only written once
        System.out.println("The lord is alerted to the incoming attack.");
        player.changeIntelligence(10);
        player.earnPoints(10);
        player.setQuestProgress(4);
    }

    private static String readChoice(Scanner input) {
        String choice;
        do {
            choice = input.nextLine();
            if (!choice.equals("1") && !choice.equals("2")) {
                System.out.println("Please choose 1 or 2.");
            }
        } while (!choice.equals("1") && !choice.equals("2"));
        return choice;
    }
}
