import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MapTest {
    @Test
    public void testThatMapIsEmpty() {
        Map map = new Map();

        assertTrue(map.isEmpty());
    }
    @Test
    public void testThatMapCanAddAnEntry() {
        Map map = new Map();

        map.put(24, "Magdalene");

        assertEquals(1, map.size());
    }
    @Test
    public void testThatMapCanGetAValue() {
        Map map = new Map();

        map.put(24, "Magdalene");

        assertEquals("Magdalene", map.get(24));
    }
    @Test
    public void testThatMapCanUpdateAValue() {
        Map map = new Map();

        map.put(24, "Magdalene");
        map.put(24, "Mary");

        assertEquals("Mary", map.get(24));
        assertEquals(1, map.size());

    }
    @Test
    public void testThatMapCanRemoveAnEntry() {
        Map map = new Map();

        map.put(24, "Magdalene");

        map.remove(24);

        assertTrue(map.isEmpty());
    }
    @Test
    public void testThatMapContainsKey() {
        Map map = new Map();

        map.put(24, "Magdalene");

        assertTrue(map.containsKey(24));
        assertFalse(map.containsKey(25));
    }
    @Test
    public void testThatMapContainsValue() {
        Map map = new Map();

        map.put(24, "Magdalene");

        assertTrue(map.containsValue("Magdalene"));
        assertFalse(map.containsValue("Mary"));
    }
    @Test
    public void testThatMapCanBeCleared() {
        Map map = new Map();

        map.put(24, "Magdalene");
        map.put(25, "Mary");
        map.clear();

        assertEquals(0, map.size());
    }
    @Test
    public void testThatMapAllowsDuplicateValues() {
        Map map = new Map();

        map.put(24, "Magdalene");
        map.put(25, "Magdalene");

        assertEquals(2, map.size());
    }
    @Test
    public void testThatNonExistingKeyReturnsNull() {
        Map map = new Map();

        assertNull(map.get(24));
    }
}
