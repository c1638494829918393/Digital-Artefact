package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import player.UserPlayer;

public class UserPlayerTest {

    private UserPlayer player;

    // a fresh player before every test so tests don't affect each other
    @BeforeEach
    void setUp() {
        player = new UserPlayer();
    }

    @Test
    void newPlayerStartsWithDefaultStats() {
        assertEquals(100, player.getHealth());
        assertEquals(0, player.getIntelligence());
        assertEquals(0, player.getStrength());
        assertEquals(0, player.getPoints());
        assertEquals(1, player.getQuestProgress());
        assertFalse(player.getHasCake());
        assertFalse(player.getGameCompleted());
    }

    @Test
    void rewardsStackPastTen() {
        // this used to stay at 10 because the cap was Math.min(10, ...)
        player.changeIntelligence(10);
        player.changeIntelligence(10);
        player.changeIntelligence(10);
        assertEquals(30, player.getIntelligence());
    }

    @Test
    void statsCannotGoAbove100() {
        player.changeStrength(150);
        assertEquals(100, player.getStrength());
    }

    @Test
    void statsCannotGoBelowZero() {
        player.changeIntelligence(-20);
        assertEquals(0, player.getIntelligence());
    }

    @Test
    void healthCannotGoAbove100() {
        // a potion at full health should not give extra health
        player.changeHealth(25);
        assertEquals(100, player.getHealth());
    }

    @Test
    void healthStopsAtZero() {
        player.changeHealth(-150);
        assertEquals(0, player.getHealth());
    }

    @Test
    void earnPointsAddsToTotal() {
        player.earnPoints(10);
        player.earnPoints(20);
        assertEquals(30, player.getPoints());
    }

    @Test
    void pointsCannotGoNegative() {
        player.changePoints(-50);
        assertEquals(0, player.getPoints());
    }

    @Test
    void questProgressCanBeUpdated() {
        player.setQuestProgress(3);
        assertEquals(3, player.getQuestProgress());
    }

    @Test
    void cakeAndGameCompletedCanBeSet() {
        player.setHasCake(true);
        player.setGameCompleted(true);
        assertTrue(player.getHasCake());
        assertTrue(player.getGameCompleted());
    }
}
