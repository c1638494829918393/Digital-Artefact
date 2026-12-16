package menu;

import java.util.Scanner;
import logic.Enemy;
import logic.Fight;
import logic.Quest;
import logic.Typewriter;
import player.UserPlayer;

// secret quest 4: the Dragon Emperor, beaten with a joke (30 intelligence), a fight (30 strength) or the cake
public class DragonFight extends Quest {

    // jokes the player can tell the dragon, one is picked at random
    static String[] jokes = {
            "Why did the knight run away from the dragon? He was feeling a bit too toasty.",
            "What do you call a dragon with no wings? A really big lizard with anger issues.",
            "Why don't dragons ever pay for dinner? They always bring their own flame-grill."
    };

    public DragonFight() {
        super("the dragon emperor", 4);
    }

    @Override
    public void start(UserPlayer player, Scanner input) {
        Typewriter.type("The lord orders the guard to ring the bell\n"
                + "... panic spreads across the city as everyone rushes to a safe place\n"
                + "the lord, thankful of your attempts to save his city, has asked you to stay at the castle and help guard him, you accepted\n"
                + "in the distance you hear a deafening roar, you look to the twilight sky and see.. a dragon?!");
        Typewriter.type(
                "The Dragon lands in front of you, and introduces himself, he does not seem happy you managed to get rid of his wolf army\n"
                        + "'Who dares stand in my way?'");

        // work out which options the player has unlocked
        boolean canJoke = player.getIntelligence() >= 30;
        boolean canFight = player.getStrength() >= 30;
        boolean canGiveCake = player.getHasCake();

        // no way to deal with the dragon means game over
        if (!canJoke && !canFight && !canGiveCake) {
            Typewriter.type("You have nothing that can stop the Dragon Emperor...");
            player.changeHealth(-player.getHealth());
            return;
        }

        System.out.println("What do you do?");
        System.out.println("1. Reason with the emperor, he seems wise and old");
        System.out.println("2. Fight, its all you know");
        System.out.println("3. Offer him a snack");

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
                System.out.println("You aren't clever/strong enough yet, or you don't have what he wants.");
            } else {
                System.out.println("Please choose 1, 2 or 3.");
            }
        }
    }

    private void tellJoke(UserPlayer player) {
        int pick = (int) (Math.random() * jokes.length);
        Typewriter.type("You clear your throat... '" + jokes[pick] + "'");
        Typewriter.type(
                "The Dragon looks at you confused, then the joke hits, He laughs so hard he decides to leave you alone and fly away. Forgetting his plot to take over the city");
        dragonBeaten(player);
    }

    private void fightDragon(UserPlayer player, Scanner input) {
        System.out.println("You are brave but the blood of your enemies fuels you...");
        Enemy dragon = new Enemy(180, 25, 10);
        System.out.println("starting fight...");
        Fight.start(player, dragon, input);

        if (dragon.getEnemyHealth() <= 0) {
            dragonBeaten(player);
        }
    }

    private void giveCake(UserPlayer player) {
        player.setHasCake(false);
        Typewriter.type(
                "You pull out the cake, with the intention to eat it yourself. This distracts the dragon and he looks at you enviously");
        Typewriter.type("'i-is that cake' he asks, almost sheepishly");
        Typewriter.type(
                "you offer the dragon the cake, you dont really have a choice and you feel kinda sad about giving up the cake");
        Typewriter.type(
                "The dragon is somewhat pleased by this unwilling offering, looking around at how his army has scattered, it abandons all pride and flies away,\n"
                        + "but something tells you he will be back ");
        dragonBeaten(player);
    }

    // every way of beating the dragon ends here
    private void dragonBeaten(UserPlayer player) {
        complete(player, 0, 0, 50);
        player.setGameCompleted(true);
        Typewriter.type("*** you win! For now... ***");
    }
}