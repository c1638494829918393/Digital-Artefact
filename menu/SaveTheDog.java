package menu;

import java.util.Scanner;
import logic.Typewriter;
import player.UserPlayer;

public class SaveTheDog {

    public static void start(UserPlayer player, Scanner input) {
            

            Typewriter.type("You are walking down a dark forest, its a dry January and you can smell smoke in the distance,\n" 
            + "Lost in your own thoughs and the faint whining of a small animal forces you back into reality \n"
            + "You see a small wolf pup struggling to get out of a bear trap!");
            System.out.println("Do you save the pup? (y/n)");
            String response = input.nextLine().trim();

            // keeps asking until the player answers yes or no
            while (!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("y")
                    && !response.equalsIgnoreCase("no") && !response.equalsIgnoreCase("n")) {
                System.out.println("Please answer yes or no to continue.");
                response = input.nextLine().trim();
            }

            boolean questCompleted = false;

            if (response.equalsIgnoreCase("yes") || response.equalsIgnoreCase("y")) {
                Typewriter.type("you carefully reach out and free the pup, it yelps as a thank you and runs off into the bushes, you feel smarter somehow");
                player.changeIntelligence(+10);
                player.changeStrength(+10);
                questCompleted = true;
            } else if (response.equalsIgnoreCase("no") || response.equalsIgnoreCase("n")) {
                Typewriter.type("you walk away, its not your buisness");
                Typewriter.type("you hear shuffling, you turn around and the wolf has managed to let itself out, it will remember your cruelty, and that makes you feel stronger");
                player.changeStrength(+10);
                questCompleted = true;
            }

                if (questCompleted) {
                player.earnPoints(10);
                player.setQuestProgress(2);
                SaveTheForest.start(player, input);
            } else {
                System.out.println("Please answer yes or no to continue.");
            }

}
}