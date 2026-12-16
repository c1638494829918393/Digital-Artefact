package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Scanner;
import logic.Shop;
import org.junit.jupiter.api.Test;
import player.UserPlayer;

public class ShopTest {

    // the Scanner reads these lines instead of the keyboard, "0" leaves the shop
    private Scanner answers(String text) {
        return new Scanner(text);
    }

    @Test
    void buyingCakeCosts20Points() {
        UserPlayer player = new UserPlayer();
        player.changePoints(30);
        Shop.open(player, answers("1\n0\n"));
        assertTrue(player.getHasCake());
        assertEquals(10, player.getPoints());
    }

    @Test
    void cannotBuyCakeWithoutEnoughPoints() {
        UserPlayer player = new UserPlayer();
        player.changePoints(10);
        Shop.open(player, answers("1\n0\n"));
        assertFalse(player.getHasCake());
        assertEquals(10, player.getPoints());
    }

    @Test
    void cannotBuyASecondCake() {
        UserPlayer player = new UserPlayer();
        player.changePoints(50);
        Shop.open(player, answers("1\n1\n0\n"));
        assertEquals(30, player.getPoints());
    }

    @Test
    void potionHealsAndCosts10Points() {
        UserPlayer player = new UserPlayer();
        player.changePoints(10);
        player.changeHealth(-60);
        Shop.open(player, answers("2\n0\n"));
        assertEquals(65, player.getHealth());
        assertEquals(0, player.getPoints());
    }

    @Test
    void noPotionSoldAtFullHealth() {
        UserPlayer player = new UserPlayer();
        player.changePoints(10);
        Shop.open(player, answers("2\n0\n"));
        assertEquals(10, player.getPoints());
    }

    @Test
    void invalidChoiceDoesNotBuyAnything() {
        UserPlayer player = new UserPlayer();
        player.changePoints(30);
        Shop.open(player, answers("hello\n5\n0\n"));
        assertEquals(30, player.getPoints());
        assertFalse(player.getHasCake());
    }
}
