package logic;

// prints story text slowly to make the game feel more immersive
public class Typewriter {

    // milliseconds to wait between each letter
    private static int delay = 15;

    // 0 turns the typing effect off
    public static void setDelay(int milliseconds) {
        delay = milliseconds;
    }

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
