import java.util.Scanner;

public class saveTheForest {

    public static void start(userPlayer player, Scanner input) {
        // create an enemy instance for the fight
        String playerChoice;
        enemy enemy = new enemy(50, 10, 5);

        // display the quest narrative
        System.out.println(
                "You walk onwards, shuffling through the thick branches, you regret not taking the main path to the Village\n"
                        + "Reaching towards the foot, you see a large group of wolves, stood on their hind legs\n"
                        + "they are stood in armour, one is scratching its head holding a gas can, another holding a torch....\n"
                        + "they notice you\n"
                        + "they are growing angsty, talking about how you have noticed their plans to start a fire in the forst\n"
                        + "you didnt even realise until they said this...");
        System.out.println(" 'Oi...,' the leader of this pack yells out, 'whaddiya want ");

        System.out.println("Press 1 for 'I want to know what you are doing'");
        System.out.println("Press 2 for 'Thinking about wolf meat' (this will start a fight...) ");

         playerChoice = input.nextLine().trim();
        switch (playerChoice) {
            case "1":
                savetheforestP.start(player, input);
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