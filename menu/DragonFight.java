package menu;

import java.util.Scanner;
import logic.Enemy;
import logic.Fight;
import player.UserPlayer;

public class DragonFight {

    // jokes the player can tell the dragon, one is picked at random
    static String[] jokes = {
            "Why did the knight run away from the dragon? He was feeling a bit too toasty.",
            "What do you call a dragon with no wings? A really big lizard with anger issues.",
            "Why don't dragons ever pay for dinner? They always bring their own flame-grill."
    };

    public static void start(UserPlayer player, Scanner input) {
        System.out.println("The lord's reinforcements never come... instead a shadow covers the castle.");
        System.out.println("The Dragon Emperor lands in front of you. 'Who dares stand in my way?'");

        // work out which options the player has unlocked
        boolean canJoke = player.getIntelligence() >= 30;
        boolean canFight = player.getStrength() >= 30;
        boolean canGiveCake = player.getHasCake();

        // no way to deal with the dragon means game over
        if (!canJoke && !canFight && !canGiveCake) {
            System.out.println("You have nothing that can stop the Dragon Emperor...");
            player.changeHealth(-player.getHealth());
            return;
        }

        System.out.println("What do you do?");
        System.out.println("1. Tell a joke (needs 30 intelligence)");
        System.out.println("2. Fight the dragon (needs 30 strength)");
        System.out.println("3. Offer the cake (needs a cake from the shop)");

        // keeps asking until the player picks an option they have unlocked
        boolean done = false;
        while (!done) {
            String choice = input.nextLine().trim();

            if (choice.equals("1") && canJoke) {
                tellJoke(player);
                done = true;
            } else if (choice.equals("2") && canFight) {
                fightDragon(player, input);
                done = true;
            } else if (choice.equals("3") && canGiveCake) {
                giveCake(player);
                done = true;
            } else if (choice.equals("1") || choice.equals("2") || choice.equals("3")) {
                System.out.println("You aren't ready for that yet, choose something else.");
            } else {
                System.out.println("Please choose 1, 2 or 3.");
            }
        }
    }

    static void tellJoke(UserPlayer player) {
        int pick = (int) (Math.random() * jokes.length);
        System.out.println("You clear your throat... '" + jokes[pick] + "'");
        System.out.println("The Dragon Emperor laughs so hard the castle shakes. He flies away chuckling.");
        dragonBeaten(player);
    }

    static void fightDragon(UserPlayer player, Scanner input) {
        Enemy dragon = new Enemy(180, 25, 10);
        System.out.println("starting fight...");
        Fight.start(player, dragon, input);
        if (dragon.getEnemyHealth() <= 0) {
            dragonBeaten(player);
        }
    }

    static void giveCake(UserPlayer player) {
        player.setHasCake(false);
        System.out.println("You hold out the cake. The Dragon Emperor sniffs it... and swallows it whole.");
        System.out.println("'Nobody has ever brought me cake before,' he says, and leaves peacefully.");
        dragonBeaten(player);
    }

    // every way of beating the dragon ends here
    static void dragonBeaten(UserPlayer player) {
        player.earnPoints(50);
        player.setQuestProgress(5);
        player.setGameCompleted(true);
        System.out.println("*** YOU WIN - the City of Willow is saved! ***");
    }
}