package menu;

import java.util.Scanner;
import logic.Typewriter;
import logic.Enemy;
import logic.Fight;
import player.UserPlayer;

public class SaveTheForest {

    public static void start(UserPlayer player, Scanner input) {
        // create an enemy instance for the fight
        String playerChoice;
        Enemy enemy = new Enemy(50, 10, 5);

        // display the quest narrative
        Typewriter.type(
                "You walk onwards, shuffling through the thick branches, you regret not taking the main path to the Village\n"
                        + "Reaching towards the foot, you see a large group of wolves, stood on their hind legs\n"
                        + "they are stood in armour, one is scratching its head holding a gas can, another holding a torch....\n"
                        + "they notice you\n"
                        + "they are growing angsty, talking about how you have noticed their plans to start a fire in the forst\n"
                        + "you didnt even realise until they said this...");
        Typewriter.type(" 'Oi...,' the leader of this pack yells out, 'whaddiya want ");

        System.out.println("Press 1 for 'I want to know what you are doing'");
        System.out.println("Press 2 for 'Thinking about wolf meat' (this will start a fight...) ");

        playerChoice = SaveTheForestTalk.getChoice(input);
        switch (playerChoice) {
            case "1":
                SaveTheForestTalk.start(player, input);
                break;
            case "2":
                fight(player, input, enemy);
                break;
            default:
                System.out.println("Please choose 1 or 2.");
        }

    }

    // method to handle the fight sequence
    static void fight(UserPlayer player, Scanner input, Enemy enemy) {
        System.out.println("starting fight...");
        Fight.start(player, enemy, input);
        if (enemy.getEnemyHealth() <= 0) {
            player.changeStrength(10);
            player.earnPoints(10);
            player.setQuestProgress(3);
            Typewriter.type("You leave the forest and see a small stall selling wares");
        }
    }

}