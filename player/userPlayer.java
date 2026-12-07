public class userPlayer {

    //declare player name
    //player health
    //player inventory?
    //player luck calculator
    //player points
    private int intelligence = 0;
    private int strength = 0;
    private int points = 0;
    private int health = 100;
    private String playerName;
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

// methods to change player stats
    public void changeIntelligence(int amount) {
        intelligence = Math.max(0, Math.min(10, intelligence + amount));
    }

    public void changeHealth(int amount) {
        health = Math.max(0, Math.min(100, health + amount));
    }

    public void changePoints(int amount) {
        points = Math.max(0, points + amount);
    }

    public void changeStrength(int amount) {
        strength = Math.max(0, Math.min(10, strength + amount));
    }
    
}
