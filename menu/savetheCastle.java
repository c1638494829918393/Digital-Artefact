import java.util.Scanner;

public class savetheCastle {

    public static void start(userPlayer player, Scanner input) {
        // create a enemy 
        String playerChoice;
        enemy enemy = new enemy(60, 15, 5);

        // player gets to castle to warn lord
        System.out.println(
                "you run out of the forest, you need to warn the town\n"
                        + "the guards must be alerted...");
        System.out.println(" you run to the steps of the castle, soldiers already engage in a standoff with the standing wolves, these ones in armour and holding wooden spears ");

        System.out.println("1. Hey you have to stop this right now'");
        System.out.println("2. Join the fight ");

         playerChoice = input.nextLine().trim();
        switch (playerChoice) {
            case "1":
                savetheCastleP.start(player, input);
                break;
            case "2":
                fight(player, input, player.getHealth(), player.getIntelligence(), player.getStrength(), enemy);
                break;
            default:
                System.out.println("Please choose 1 or 2.");
        }

    }

    // method to handle the fight sequence
    static void fight(userPlayer player, Scanner input, int playerHealth, int intelligence,
            int strength, enemy enemy) {
        System.out.println("starting fight...");
        fight.start(player.getPlayerName(), playerHealth, enemy, intelligence, strength, input);
        if (enemy.getEnemyHealth() <= 0) {
            player.changeStrength(10);
            player.earnPoints(10);
            player.setQuestProgress(3);
            savetheCastle.start(player, input);
        }
    }

    static void savetheforestP(userPlayer player, Scanner input) {
        savetheforestP.start(player, input);
    }



}