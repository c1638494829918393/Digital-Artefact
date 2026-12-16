package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Scanner;
import logic.InputHelper;
import org.junit.jupiter.api.Test;

public class InputHelperTest {

    @Test
    void getChoiceSkipsInvalidAnswers() {
        // blank, a letter and 5 are ignored until a valid 2 is typed
        assertEquals("2", InputHelper.getChoice(new Scanner("\nx\n5\n2\n")));
    }

    @Test
    void getChoiceIgnoresSpaces() {
        // "1 " with a space used to send the player back to the menu
        assertEquals("1", InputHelper.getChoice(new Scanner("1 \n")));
    }

    @Test
    void getNameRejectsBlankNames() {
        // blank and spaces-only names are skipped
        assertEquals("iram", InputHelper.getName(new Scanner("\n   \niram\n")));
    }
}
