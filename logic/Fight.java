package logic;

import java.util.Scanner;
import player.UserPlayer;

public class Fight {

    //passes player object in so damage taken stays after fights
    public static void start(UserPlayer player, Enemy enemy, Scanner input) {
        while (player.getHealth() > 0 && enemy.getEnemyHealth() > 0) {
            System.out.println(player.getPlayerName() + "'s Health: " + player.getHealth());
            System.out.println("Enemy's Health: " + enemy.getEnemyHealth());
            System.out.println("Choose your action: (1) Attack (2) Defend");
            String choice = input.nextLine().trim();
            boolean defending = false;

            if (choice.equals("1")) {
                // Player attack
                int damage = (int) (Math.random() * 20) + 1 + player.getStrength(); // Damage is influenced by strength
                enemy.takeDamage(damage);
                System.out.println(player.getPlayerName() + " attacks the enemy for " + damage + " damage!");
            } else if (choice.equals("2")) {
                // Player defend
                defending = true;
                System.out.println(player.getPlayerName() + " defends against the enemy's attack!");
            } else {
                System.out.println("Invalid choice! You lose your turn.");
            }

            // Enemy attack
            if (enemy.getEnemyHealth() > 0) {
                int enemyDamage = (int) (Math.random() * enemy.getEnemyStrength()) + 1; // stronger enemies hit harder
                if (defending) {
                    enemyDamage = enemyDamage / 2;
                }
                player.changeHealth(-enemyDamage);
                System.out.println("The enemy attacks " + player.getPlayerName() + " for " + enemyDamage + " damage!");
            }
        }

        if (player.getHealth() <= 0) {
            System.out.println(player.getPlayerName() + " has been defeated!");
        } else {
            System.out.println("The enemy has been defeated!");
        }
    }
}