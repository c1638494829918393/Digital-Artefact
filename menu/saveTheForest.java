import java.util.Scanner;

public class saveTheForest {

    public static void start(userPlayer player, Scanner input) {

         enemy enemy = new enemy(50, 10, 5);

        System.out.println(
                "You walk onwards, shuffling through the thick branches, you regret not taking the main path to the Village\n"
                        + "Reaching towards");

        fight(player, input, player.getHealth(), enemy.getEnemyHealth(), player.getIntelligence(), player.getStrength());
    }

    static void fight(userPlayer player, Scanner input, int playerHealth, int enemyHealth, int intelligence,
            int strength) {
        System.out.println("starting fight...");
        fight.start(player.getPlayerName(), playerHealth, enemyHealth, intelligence, strength);
    }
}