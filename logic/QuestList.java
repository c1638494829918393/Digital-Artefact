package logic;

// prints the list of quests so the player can see what is done, what is next and what is still locked
public class QuestList {

    // prints every quest as done, current or locked, the last quest stays secret (???) until the castle is saved
    public static void printQuests(Quest[] quests, int progress) {
        System.out.println("--- quests ---");
        for (int i = 0; i < quests.length; i++) {
            int questNumber = quests[i].getQuestNumber();

            String status;
            if (questNumber < progress) {
                status = "done";
            } else if (questNumber == progress) {
                status = "current";
            } else {
                status = "locked";
            }

            String name = quests[i].getName();
            if (i == quests.length - 1 && progress < quests.length) {
                name = "???";
            }

            System.out.println(questNumber + ". " + name + " [" + status + "]");
        }
    }
}
