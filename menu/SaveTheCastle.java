package menu;

import java.util.Scanner;
import logic.Typewriter;
import logic.Enemy;
import logic.Fight;
import player.UserPlayer;

public class SaveTheCastle {

    public static void start(UserPlayer player, Scanner input) {
        // create a enemy 
        String playerChoice;
        Enemy enemy = new Enemy(60, 15, 5);

        // player gets to castle to warn lord
        Typewriter.type(
                "you run out of the forest, you need to warn the town\n"
                        + "the guards must be alerted...");
        Typewriter.type(" you run to the steps of the castle, soldiers already engage in a standoff with the standing wolves, these ones in armour and holding wooden spears ");

        System.out.println("1. Hey you have to stop this right now");
        System.out.println("2. Join the fight ");

        playerChoice = SaveTheCastleTalk.getChoice(input);
        switch (playerChoice) {
            case "1":
                SaveTheCastleTalk.start(player, input);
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
            player.setQuestProgress(4);
            Typewriter.type("With the wolves defeated, you alert the lord about the attack.");
        }
    }
}
