package logic;

import java.util.Scanner;
import player.UserPlayer;

// parent class for all the quests
public abstract class Quest {

    private String name;
    private int questNumber;

    public Quest(String name, int questNumber) {
        this.name = name;
        this.questNumber = questNumber;
    }

    public String getName() {
        return name;
    }

    public int getQuestNumber() {
        return questNumber;
    }

    // each quest writes its own start
    public abstract void start(UserPlayer player, Scanner input);

    // gives rewards and moves to the next quest
    protected void complete(UserPlayer player, int intelligence, int strength, int points) {
        player.changeIntelligence(intelligence);
        player.changeStrength(strength);
        player.earnPoints(points);
        player.setQuestProgress(questNumber + 1);
    }

    // runs a fight and returns true if the player won
    protected boolean fight(UserPlayer player, Scanner input, Enemy enemy) {
        System.out.println("starting fight...");
        Fight.start(player, enemy, input);
        return enemy.getEnemyHealth() <= 0;
    }
}
