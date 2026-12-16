package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Scanner;
import logic.Enemy;
import logic.Fight;
import logic.Typewriter;
import menu.DragonFight;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import player.UserPlayer;

public class DragonFightTest {

    private UserPlayer player;

    @BeforeEach
    void setUp() {
        Typewriter.setDelay(0); // no typing effect so the tests run fast
        player = new UserPlayer();
        player.setQuestProgress(4);
    }

    @Test
    void jokeWinsWith30Intelligence() {
        player.changeIntelligence(30);
        new DragonFight().start(player, new Scanner("1\n"));
        assertTrue(player.getGameCompleted());
        assertEquals(50, player.getPoints());
        assertEquals(5, player.getQuestProgress());
    }

    @Test
    void cakeWinsAndIsUsedUp() {
        player.setHasCake(true);
        new DragonFight().start(player, new Scanner("3\n"));
        assertTrue(player.getGameCompleted());
        assertFalse(player.getHasCake());
    }

    @Test
    void lockedOptionAsksAgain() {
        // 1 and 2 are locked with no stats, so only the cake (3) works
        player.setHasCake(true);
        new DragonFight().start(player, new Scanner("1\n2\n3\n"));
        assertTrue(player.getGameCompleted());
    }

    @Test
    void noUsableOptionIsGameOver() {
        new DragonFight().start(player, new Scanner(""));
        assertEquals(0, player.getHealth());
        assertFalse(player.getGameCompleted());
    }

    @Test
    void strongPlayerWinsFightInOneHit() {
        // with 100 strength every hit does over 100 damage, so the result is not random
        player.changeStrength(100);
        Enemy wolf = new Enemy(50, 10, 5);
        Fight.start(player, wolf, new Scanner("1\n"));
        assertEquals(0, wolf.getEnemyHealth());
        assertEquals(100, player.getHealth());
    }
}
