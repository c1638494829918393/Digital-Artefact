package logic;

public class Typewriter {

    // milliseconds to wait between each letter, set to 0 to turn the effect off
    public static int delay = 15;

    // prints the story one letter at a time so it feels like it is being told to the player
    public static void type(String text) {
        for (int i = 0; i < text.length(); i++) {
            System.out.print(text.charAt(i));
            System.out.flush(); // show the letter straight away instead of waiting for the whole line
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // stop pausing if the program is interrupted
            }
        }
        System.out.println();
    }
}
