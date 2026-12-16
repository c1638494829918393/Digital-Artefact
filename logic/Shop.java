package logic;

import java.util.Scanner;
import player.UserPlayer;

public class Shop {

    //items sold in the shop and prices
    static String[] itemNames = {"cake", "health potion (+25 health)"};
    static int[] itemPrices = {20, 10};

    public static void open(UserPlayer player, Scanner input) {
        String choice = "";

        // while loop to keep shop open
        while (!choice.equals("0")) {
            System.out.println("**************************************");
            System.out.println(" *--- shop ---* ");
            System.out.println("You have " + player.getPoints() + " points and " + player.getHealth() + " health");
            for (int i = 0; i < itemNames.length; i++) {
                System.out.println((i + 1) + ". " + itemNames[i] + " - " + itemPrices[i] + " points");
            }
            System.out.println("0. leave the shop");
            System.out.println("**************************************");

            choice = input.nextLine().trim();

            if (choice.equals("1")) {
                if (player.getHasCake()) {
                    System.out.println("You already have a cake, the shopkeeper won't sell you another");
                } else if (player.getPoints() < itemPrices[0]) {
                    System.out.println("You can't afford the cake");
                } else {
                    player.changePoints(-itemPrices[0]);
                    player.setHasCake(true);
                    System.out.println("You bought a cake, it smells amazing... maybe someone important would like it");
                }
            } else if (choice.equals("2")) {
                if (player.getPoints() < itemPrices[1]) {
                    System.out.println("You can't afford the health potion");
                } else if (player.getHealth() >= 100) {
                    System.out.println("You are already at full health");
                } else {
                    player.changePoints(-itemPrices[1]);
                    player.changeHealth(25);
                    System.out.println("You drink the potion, health is now " + player.getHealth());
                }
                //shop exit and input validation
            } else if (choice.equals("0")) {
                System.out.println("You leave the shop");
            } else {
                System.out.println("Please choose 1, 2 or 0");
            }
        }
    }
}