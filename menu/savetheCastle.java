import java.util.Scanner;

public class savetheCastle {

    public static void start(userPlayer player, Scanner input) {
        enemy castleEnemy = new enemy(60, 12, 5);

        System.out.println("You hurry to the castle to warn the lord about the wolves.");
        System.out.println("You find wolves in the courtyard, moving among the guards.");
        System.out.println("Press 1 to try to negotiate with the wolves.");
        System.out.println("Press 2 to fight the wolves.");

        String playerChoice = input.nextLine();
        switch (playerChoice) {
            case "1":
                savetheCastleP.start(player, input);
                break;
            case "2":
                fight(player, input, player.getHealth(), player.getIntelligence(),
                        player.getStrength(), castleEnemy);
                break;
            default:
                System.out.println("Please choose 1 or 2.");
        }
    }

    static void fight(userPlayer player, Scanner input, int playerHealth, int intelligence,
            int strength, enemy enemy) {
        System.out.println("You defend the castle from the wolves.");
        fight.start(player.getPlayerName(), playerHealth, enemy, intelligence, strength, input);
        if (enemy.getEnemyHealth() <= 0) {
            System.out.println("With the wolves defeated, you alert the lord about the attack.");
            player.setQuestProgress(4);
        }
    }

    static void savetheCastleP(userPlayer player, Scanner input) {
        savetheCastleP.start(player, input);
    }
}
