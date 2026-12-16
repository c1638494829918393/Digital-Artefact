package player;

public class UserPlayer {

    private int intelligence = 0;
    private int strength = 0;
    private int points = 0;
    private int health = 100;
    private String playerName;
    private int questProgress = 1; // which quest the player is on, 1 = save the pup
    private boolean gameCompleted = false; // set to true when the dragon is beaten
    private boolean hasCake = false; // boolean to check if player has bought from shop
    // constructor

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

    // methods to change player stats
    public void changeIntelligence(int amount) {
        intelligence = Math.max(0, Math.min(100, intelligence + amount));
    }

    public void changeHealth(int amount) {
        health = Math.max(0, Math.min(100, health + amount));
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
        strength = Math.max(0, Math.min(100, strength + amount));
    }

    public boolean getGameCompleted() {
        return gameCompleted;
    }

    public void setGameCompleted(boolean completed) {
        gameCompleted = completed;
    }

}
