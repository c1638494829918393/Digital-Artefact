package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import logic.Enemy;
import org.junit.jupiter.api.Test;

public class EnemyTest {

    @Test
    void takeDamageLowersHealth() {
        Enemy wolf = new Enemy(50, 10, 5);
        wolf.takeDamage(20);
        assertEquals(30, wolf.getEnemyHealth());
    }

    @Test
    void healthDoesNotGoBelowZero() {
        Enemy wolf = new Enemy(50, 10, 5);
        wolf.takeDamage(80);
        assertEquals(0, wolf.getEnemyHealth());
    }

    @Test
    void constructorSetsStats() {
        Enemy dragon = new Enemy(180, 25, 10);
        assertEquals(180, dragon.getEnemyHealth());
        assertEquals(25, dragon.getEnemyStrength());
        assertEquals(10, dragon.getEnemyDefence());
    }
}
