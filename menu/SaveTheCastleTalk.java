package menu;

import java.util.Scanner;
import logic.Typewriter;
import logic.Enemy;
import player.UserPlayer;

public class SaveTheCastleTalk {

    public static void start(UserPlayer player, Scanner input) {
        Typewriter.type("You have chosen to talk to the wolves...");

        Enemy castleEnemy = new Enemy(60, 15, 5);
        // negotiation or fight
        System.out.println("What do you say?");
        System.out.println("1. Explain in great detail ");
        System.out.println("2. Your friends have already left, its just you.");

        String choice = getChoice(input);

        if (choice.equals("1")) {
            if (player.getIntelligence() >= 20) {
                Typewriter.type("The wolves listen to you blabber on about the morals and ethics of town raiding, evetually they forget why they are here and run off  ");
                negotiationWon(player, input);
            } else {
                System.out.println("Choose:");
                System.out.println("1. uh.. please stop?");
                System.out.println("2. Your friends have all left you, I spoke to them before and they have abandoned the plan");

                String response = getChoice(input);

                if (response.equals("2")) {
                    Typewriter.type("the wolves stare back at you in what was at first disbelief.");
                    Typewriter.type(
                            "They realise the forest should be on fire by now, and that they have truly been left behind");
                    negotiationWon(player, input);
                } else {
                    Typewriter.type(
                            "Your cowardly words enrage the fighter wolves, they decide to finish off the work they started.");
                    SaveTheCastle.fight(player, input, castleEnemy);
                }
            }
        } else {
            SaveTheCastle.fight(player, input, castleEnemy);
        }
    }

    // keeps asking until the player types 1 or 2, then gives back their answer
    public static String getChoice(Scanner input) {
        String choice = input.nextLine().trim();

        while (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Please choose 1 or 2.");
            choice = input.nextLine().trim();
        }

        return choice;
    }

    // rewards for talking
    public static void negotiationWon(UserPlayer player, Scanner input) {
        player.changeIntelligence(10);
        player.earnPoints(10);
        player.setQuestProgress(4);
        Typewriter.type(
                "The lord has been alerted to the incoming attack, and has asked for reinforcements from the capital");
    }
}