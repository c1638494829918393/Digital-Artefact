package logic;

public class QuestList {

  //array for quest list, hidden quest is shown as ??? until the castle is saved
    static String[] questNames = {"save the pup", "save the forest", "save the castle", "the dragon emperor"};

    // prints every quest as done, current or locked, based on which quest the player is on
    public static void printQuests(int progress) {
        System.out.println("--- quests ---");
        for (int i = 0; i < questNames.length; i++) {
            int questNumber = i + 1;
// determine the status of the quest based on the player's progress
            String status;
            if (questNumber < progress) {
                status = "done";
            } else if (questNumber == progress) {
                status = "current";
            } else {
                status = "locked";
            }
// keep the secret quest a secret until the castle is saved
            String name = questNames[i];
            // keep the secret quest a secret until the castle is saved
            if (i == questNames.length - 1 && progress < questNames.length) {
                name = "???";
            }
// print the quest number, name, and status
            System.out.println(questNumber + ". " + name + " [" + status + "]");
        }
    }
}
    

