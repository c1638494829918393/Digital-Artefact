package menu;

import java.util.Scanner;
import logic.Quest;
import logic.Typewriter;
import player.UserPlayer;

// quest 1: the player finds a wolf pup in a trap and decides whether to save it
public class SaveTheDog extends Quest {

    public SaveTheDog() {
        super("save the pup", 1);
    }

    @Override
    public void start(UserPlayer player, Scanner input) {
        Typewriter.type("You are walking down a dark forest, its a dry January and you can smell smoke in the distance,\n"
                + "Lost in your own thoughts and the faint whining of a small animal forces you back into reality \n"
                + "You see a small wolf pup struggling to get out of a bear trap!");
        System.out.println("Do you save the pup? (y/n)");
        String response = input.nextLine().trim();

        // keeps asking until the player answers yes or no
        while (!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("y")
                && !response.equalsIgnoreCase("no") && !response.equalsIgnoreCase("n")) {
            System.out.println("Please answer yes or no to continue.");
            response = input.nextLine().trim();
        }

        if (response.equalsIgnoreCase("yes") || response.equalsIgnoreCase("y")) {
            Typewriter.type("you carefully reach out and free the pup, it yelps as a thank you and runs off into the bushes, you feel smarter somehow");
            complete(player, 10, 10, 10);
        } else {
            Typewriter.type("you walk away, its not your business");
            Typewriter.type("you hear shuffling, you turn around and the wolf has managed to let itself out, it will remember your cruelty, and that makes you feel stronger");
            complete(player, 0, 10, 10);
        }

        // the story carries straight on into the forest
        new SaveTheForest().start(player, input);
    }
}
