import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SetTest {
    private Set set;

    @BeforeEach
    public void setup() {
        set = new Set();
    }
    @Test
    public void testSetIsEmpty() {
        assertTrue(set.isEmpty());
    }
    @Test
    public void testSetIsNotEmptyAfterAdding() {
        set.add(10);

        assertFalse(set.isEmpty());
    }
    @Test
    public void testSetSizeAfterAddingElements() {
        set.add(10);
        set.add(20);
        set.add(30);

        assertEquals(3, set.size());
    }
    @Test
    public void testSetDoesNotAllowDuplicates() {
        set.add(10);
        set.add(20);
        set.add(10);

        assertEquals(2, set.size());
    }
    @Test
    public void testEmptySetSizeIsZero() {
       assertEquals(0,set.size());
    }
    @Test
    public void testSetContainsElement() {
        set.add(10);
        set.add(20);
        set.add(30);

        assertTrue(set.contains(20));
    }
    @Test
    public void testSetDoesNotContainElement() {
        set.add(10);
        set.add(20);

        assertFalse(set.contains(50));
    }
    @Test
    public void testEmptySetContainsNoElements() {
       assertFalse(set.contains(10));
    }
    @Test
    public void testSetCanRemoveElements() {
        set.add(10);
        set.add(20);
        set.add(30);

        set.remove(20);

        assertEquals(2, set.size());
        assertFalse(set.contains(20));
        assertTrue(set.contains(30));
    }
    @Test
    public void testSetCanRemoveNonExistingElement() {
        set.add(10);
        set.add(20);

        set.remove(40);

        assertEquals(2, set.size());
    }
    @Test
    public void testSetCanBeCleared(){
        set.add(10);
        set.add(20);
        set.add(30);

        set.clear();

        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
        assertFalse(set.contains(10));
    }
    @Test
    public void testSetCanAddElementAfterClearing(){
        set.add(10);
        set.clear();

        set.add(20);

        assertTrue(set.contains(20));
        assertEquals(1, set.size());
        assertFalse(set.contains(10));
    }
    }

