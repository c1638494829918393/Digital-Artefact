package menu;

import java.util.Scanner;
import logic.Enemy;
import logic.Fight;
import logic.InputHelper;
import logic.Quest;
import logic.Typewriter;
import player.UserPlayer;

// quest 3: the wolves attack the castle, the player can talk them down (needs 20 intelligence) or fight
public class SaveTheCastle extends Quest {

    public SaveTheCastle() {
        super("save the castle", 3);
    }

    @Override
    public void start(UserPlayer player, Scanner input) {
        Typewriter.type(
                "you run out of the forest, you need to warn the town\n"
                        + "the guards must be alerted...");
        Typewriter.type(" you run to the steps of the castle, soldiers already engage in a standoff with the standing wolves, these ones in armour and holding wooden spears ");

        System.out.println("1. Hey you have to stop this right now");
        System.out.println("2. Join the fight ");

        if (InputHelper.getChoice(input).equals("1")) {
            talk(player, input);
        } else {
            fightWolves(player, input);
        }
    }

    // the player tries to talk the castle wolves into leaving
    private void talk(UserPlayer player, Scanner input) {
        Typewriter.type("You have chosen to talk to the wolves...");

        System.out.println("What do you say?");
        System.out.println("1. Explain in great detail ");
        System.out.println("2. Your friends have already left, its just you.");

        if (InputHelper.getChoice(input).equals("2")) {
            fightWolves(player, input);
        } else if (player.getIntelligence() >= 20) {
            Typewriter.type("The wolves listen to you blabber on about the morals and ethics of town raiding, eventually they forget why they are here and run off  ");
            negotiationWon(player);
        } else {
            System.out.println("Choose:");
            System.out.println("1. uh.. please stop?");
            System.out.println("2. Your friends have all left you, I spoke to them before and they have abandoned the plan");

            if (InputHelper.getChoice(input).equals("2")) {
                Typewriter.type("the wolves stare back at you in what was at first disbelief.");
                Typewriter.type(
                        "They realise the forest should be on fire by now, and that they have truly been left behind");
                negotiationWon(player);
            } else {
                Typewriter.type(
                        "Your cowardly words enrage the fighter wolves, they decide to finish off the work they started.");
                fightWolves(player, input);
            }
        }
    }

    // talking the wolves down rewards intelligence
    private void negotiationWon(UserPlayer player) {
        complete(player, 10, 0, 10);
        Typewriter.type(
                "The lord has been alerted to the incoming attack, and has asked for reinforcements from the capital");
    }

    // beating the wolves in a fight rewards strength
    private void fightWolves(UserPlayer player, Scanner input) {
        Enemy wolves = new Enemy(60, 15, 5);
        System.out.println("starting fight...");
        Fight.start(player, wolves, input);

        if (wolves.getEnemyHealth() <= 0) {
            complete(player, 0, 10, 10);
            Typewriter.type("With the wolves defeated, you alert the lord about the attack.");
        }
    }
}
