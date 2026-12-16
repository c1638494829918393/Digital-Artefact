package menu;

import java.util.Scanner;
import logic.Enemy;
import logic.Fight;
import logic.InputHelper;
import logic.Quest;
import logic.Typewriter;
import player.UserPlayer;

// quest 2: the player finds wolves about to burn the forest and can talk them down or fight
public class SaveTheForest extends Quest {

    public SaveTheForest() {
        super("save the forest", 2);
    }

    @Override
    public void start(UserPlayer player, Scanner input) {
        Typewriter.type(
                "You walk onwards, shuffling through the thick branches, you regret not taking the main path to the Village\n"
                        + "Reaching towards the foot, you see a large group of wolves, stood on their hind legs\n"
                        + "they are stood in armour, one is scratching its head holding a gas can, another holding a torch....\n"
                        + "they notice you\n"
                        + "they are growing angsty, talking about how you have noticed their plans to start a fire in the forest\n"
                        + "you didnt even realise until they said this...");
        Typewriter.type(" 'Oi...,' the leader of this pack yells out, 'whaddiya want ");

        System.out.println("Press 1 for 'I want to know what you are doing'");
        System.out.println("Press 2 for 'Thinking about wolf meat' (this will start a fight...) ");

        if (InputHelper.getChoice(input).equals("1")) {
            talk(player, input);
        } else {
            fightWolves(player, input);
        }
    }

    // the player tries to talk the wolves out of starting the fire
    private void talk(UserPlayer player, Scanner input) {
        Typewriter.type("You have chosen to talk to the wolves...");

        System.out.println("What do you say?");
        System.out.println("1. Don't you live in the forest? You will just end up burning your home down");
        System.out.println("2. you dont really think this will work for you will it? ");

        if (InputHelper.getChoice(input).equals("2")) {
            fightWolves(player, input);
        } else if (player.getIntelligence() >= 10) {
            Typewriter.type("You explain in extreme, long detail the risks and morals of the forest, eventually you bore the wolves enough they just give up and decide its not worth it");
            negotiationWon(player);
        } else {
            System.out.println("Choose:");
            System.out.println("1. uh.. please dont?");
            System.out.println("2. Once you start the fire, you won't be able to control how fast it spreads.");

            if (InputHelper.getChoice(input).equals("2")) {
                Typewriter.type("The wolves realize the fire could destroy their home.");
                Typewriter.type("You successfully negotiate with the wolves, and they agree not to start the fire.");
                negotiationWon(player);
            } else {
                Typewriter.type("The wolves look at you in confusion, then laugh and pick up their weapons.");
                fightWolves(player, input);
            }
        }
    }

    // talking the wolves down rewards intelligence
    private void negotiationWon(UserPlayer player) {
        complete(player, 10, 0, 10);
        Typewriter.type("You leave the forest and see a small stall selling wares");
    }

    // beating the wolves in a fight rewards strength
    private void fightWolves(UserPlayer player, Scanner input) {
        Enemy wolves = new Enemy(50, 10, 5);
        System.out.println("starting fight...");
        Fight.start(player, wolves, input);

        if (wolves.getEnemyHealth() <= 0) {
            complete(player, 0, 10, 10);
            Typewriter.type("You leave the forest and see a small stall selling wares");
        }
    }
}
