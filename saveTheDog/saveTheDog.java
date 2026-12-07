import java.util.Scanner;

public class saveTheDog {

    public static void main(String[] args) {

        String saveTheDog;
        userPlayer player = new userPlayer();
        Scanner input = new Scanner(System.in);


            System.out.println("You are walking down a dark forest!");
            System.out.println("You hear a yelp from deep in the forest!");
            System.out.println("You see a small wolf pup struggling to get out of a bear trap!");
            System.out.println("Do you save the pup? (yes/no)");
            saveTheDog = input.nextLine();

            if (saveTheDog.equalsIgnoreCase("yes")){
                System.out.println("you carefully reach out and free the pup, it yelps as a thank you and runs off");
                player.changePoints(10);
                player.changeintelligence(10);
            }else if (saveTheDog.equalsIgnoreCase("no")){
                System.out.println("you walk away, its not your buisness");
                System.out.println("you hear shuffling, you turn around and the wolf has managed to let itself out, it will remember your cruelty");
                player.changePoints(+10);
                player.changestrength(+10);
}



}
