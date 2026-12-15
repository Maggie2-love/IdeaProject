
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    Stack myStack;

    @BeforeEach
    public void setup() {
        myStack = new Stack(5);
    }

    @Test
    public void testThatStackIsEmpty() {
        Assertions.assertTrue(myStack.isEmpty());
    }

    @Test
    public void testThatIfIAddElementItWillIncrease() {
        myStack.push("10");
        assertEquals(1, myStack.size());
    }

    @Test
    public void testThatICanPushTwoElements() {
        myStack.push("10");
        myStack.push("20");
        assertEquals(2, myStack.size());
    }

    @Test
    public void testThatYouCannotPushIntoAFullStack() {
        myStack.push("10");
        myStack.push("20");
        myStack.push("30");
        myStack.push("40");
        myStack.push("50");

        try {
            myStack.push("70");

        } catch (IllegalStateException exception) {
            assertEquals("almost", exception.getMessage());
        }
    }

    @Test
    public void testThatYouCannotPopAnEmptyStack() {
        try {
            myStack.pop();
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("invalid", exception.getMessage());
        }
    }

    @Test
    public void testThatYouCanPopElementFromStack() {
        myStack.push("50");
        myStack.pop();

        assertEquals(0, myStack.size());
    }

    @Test
    public void testThatYouCanPushTwoAndPopTwoItems() {
        myStack.push("10");
        myStack.push("20");

        assertEquals("20", myStack.pop());
        assertEquals("10", myStack.pop());
    }

    @Test
    public void testThatYouCannotPeekIntoAnEmptyStack() {
        try {
            myStack.peek();
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException exception) {
            assertEquals("absent", exception.getMessage());
        }
    }

    @Test
    public void testThatYouCanPeekAtAnElement() {
        myStack.push("10");
        myStack.push("20");

        assertEquals("20", myStack.peek());
    }

    @Test
    public void testThatYouCanCheckTheSizeOfTheElementsInTheStack() {
        myStack.push("10");
        myStack.push("20");
        myStack.push("30");
        myStack.push("40");

        assertEquals(4, myStack.size());
    }
}
