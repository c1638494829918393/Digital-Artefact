import java.util.Scanner;


public class fight{

    public static void start(String playerName, int playerHealth, int enemyHealth, int intelligence, int strength) {
        Scanner input = new Scanner(System.in);
        while (playerHealth > 0 && enemyHealth > 0) {
            System.out.println(playerName + "'s Health: " + playerHealth);
            System.out.println("Enemy's Health: " + enemyHealth);
            System.out.println("Choose your action: (1) Attack (2) Defend");
            int choice = input.nextInt();
            if (choice == 1) {
                // Player attacks
                int damage = (int) (Math.random() * 20) + 1 + strength; // Damage is influenced by strength
                enemyHealth -= damage;
                System.out.println(playerName + " attacks the enemy for " + damage + " damage!");
            } else if (choice == 2) {
                // Player defends
                System.out.println(playerName + " defends against the enemy's attack!");
            } else {
                System.out.println("Invalid choice! You lose your turn.");
            }
            // Enemy attacks
            if (enemyHealth > 0) {
                int enemyDamage = (int) (Math.random() * 15) + 1;
                playerHealth -= enemyDamage;
                System.out.println("The enemy attacks " + playerName + " for " + enemyDamage + " damage!");
            }
        }
        if (playerHealth <= 0) {
            System.out.println(playerName + " has been defeated!");
        } else {
            System.out.println("The enemy has been defeated!");
        }
        
    }
}