package logic;

public class Enemy {

    // variables for enemy stats
    private int enemyHealth;
    private int enemyStrength;
    private int enemyDefence;

    // constructor to initialize enemy stats
    public Enemy(int enemyHealth, int enemyStrength, int enemyDefence) {
        this.enemyHealth = enemyHealth;
        this.enemyStrength = enemyStrength;
        this.enemyDefence = enemyDefence;
    }

    // getters for enemy stats
    public int getEnemyHealth() {
        return enemyHealth;
    }

    public int getEnemyStrength() {
        return enemyStrength;
    }

    public int getEnemyDefence() {
        return enemyDefence;
    }

    // method to reduce enemy health when taking damage
    public void takeDamage(int damage) {
        enemyHealth = Math.max(0, enemyHealth - damage);
    }
}
