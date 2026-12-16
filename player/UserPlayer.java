package player;

// keeps all the player's stats in one object so they carry over between quests
public class UserPlayer {

    private int intelligence = 0;
    private int strength = 0;
    private int points = 0;
    private int health = 100;
    private String playerName;
    private int questProgress = 1; // which quest the player is on, 1 = save the pup
    private boolean gameCompleted = false; // set to true when the dragon is beaten
    private boolean hasCake = false; // boolean to check if player has bought from shop

    public void setPlayerName(String name) {
        playerName = name;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getStrength() {
        return strength;
    }

    public int getPoints() {
        return points;
    }

    public int getHealth() {
        return health;
    }

    public int getQuestProgress() {
        return questProgress;
    }

    public void setQuestProgress(int quest) {
        questProgress = quest;
    }

    public boolean getHasCake() {
        return hasCake;
    }

    public void setHasCake(boolean cake) {
        hasCake = cake;
    }

    // keeps a stat between 0 and 100
    private int limit(int value) {
        return Math.max(0, Math.min(100, value));
    }

    // methods to change player stats
    public void changeIntelligence(int amount) {
        intelligence = limit(intelligence + amount);
    }

    public void changeHealth(int amount) {
        health = limit(health + amount);
    }

    public void changePoints(int amount) {
        points = Math.max(0, points + amount);
    }

    // method to earn points and display the total
    public void earnPoints(int amount) {
        changePoints(amount);
        System.out.println("You earned " + amount + " reward points. Total: " + points);
    }

    public void changeStrength(int amount) {
        strength = limit(strength + amount);
    }

    public boolean getGameCompleted() {
        return gameCompleted;
    }

    public void setGameCompleted(boolean completed) {
        gameCompleted = completed;
    }
}
