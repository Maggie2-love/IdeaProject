import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ButtonTest {
    @Test
     public void testThatInitialStateButtonIsOff() {
        Button button = new Button();
        assertEquals("Off", button.getCurrentState());
    }

    @Test
    public void testThatButtonCycleThroughAllStateAndBackOff() {
        Button button = new Button();

        button.pressButton();
        assertEquals("Auto Off", button.getCurrentState());

        button.pressButton();
        assertEquals("On", button.getCurrentState());

        button.pressButton();
        assertEquals("Auto On", button.getCurrentState());

        button.pressButton();
        assertEquals("Off", button.getCurrentState());
    }

}
