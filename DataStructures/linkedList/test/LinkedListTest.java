import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class LinkedListTest {
    private LinkedList list;

    @BeforeEach
    public void setUp(){
        list = new LinkedList();
    }

    @Test
    public void testLinkedListIsEmpty() {
        assertTrue(list.isEmpty());

    }
    @Test
    public void testLinkedListIsNotEmptyAfterAdding() {
        list.add(10);

        assertFalse(list.isEmpty());
    }
    @Test
    public void testLinkedListSizeAfterAdding() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
    }
    @Test
    public void testLinkedListSizeIsZero() {
        assertEquals(0, list.size());
    }
    @Test
    public void testLinkedListCanGetElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(20, list.get(1));
    }
    @Test
    public void testLinkedListCannotGetInvalidIndex() {
        list.add(10);
        list.add(20);

        try {
            list.get(5);
            fail("Expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException exception) {
            assertNotNull(exception);
        }
    }
    @Test
    public void testLinkedListCanRemoveElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.remove(1);

        assertEquals(2, list.size());
        assertEquals(30, list.get(1));

    }
    @Test
    public void testLinkedListCanRemoveFirstElement() {
        list.add(10);
        list.add(20);

        list.remove(0);

        assertEquals(20, list.get(0));
        assertEquals(1, list.size());
    }
    @Test
    public void testLinkedListCanRemoveLastElement() {
        list.add(10);
        list.add(20);

        list.remove(1);

        assertEquals(10, list.get(0));
        assertEquals(1, list.size());
    }
    @Test
    public void testLinkedListContainsElement() {
        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.contains(20));
    }
    @Test
    public void testLinkedListDoesNotContainElement() {
        list.add(10);
        list.add(20);

        assertFalse(list.contains(50));
    }
    @Test
    public void testEmptyLinkedListContainsNoElement() {
      assertFalse(list.contains(10));
    }
    @Test
    public void testLinkedListCanAddFirstElement() {
        list.add(20);
        list.add(30);

        list.addFirst(10);

        assertEquals(10, list.get(0));
        assertEquals(3, list.size());
    }
    @Test
    public void testLinkedListCanAddFirstToEmptyList() {
        list.addFirst(10);

        assertEquals(10, list.get(0));
        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
    }
    @Test
    public void testLinkedListCanAddLastElement() {
        list.add(10);
        list.add(20);

        list.addLast(30);

        assertEquals(30, list.get(2));
        assertEquals(3, list.size());
    }
    @Test
    public void testLinkedListCanAddLastToEmptyList() {
        list.addLast(10);

        assertEquals(10, list.get(0));
        assertEquals(1, list.size());
    }
    @Test
    public void testLinkedListCanRemoveFirst() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.removeFirst();

        assertEquals(20, list.get(0));
        assertEquals(2, list.size());

    }
    @Test
    public void testLinkedListCanRemoveFirstFromSingleElement() {
        list.add(10);

        list.removeFirst();

        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }
    @Test
    public void testLinkedListCanRemoveLast() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.removeLast();

        assertEquals(20, list.get(1));
        assertEquals(2, list.size());
    }
    @Test
    public void testLinkedListCanRemoveLastFromSingleElement() {
        list.add(10);

        list.removeLast();

        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }
    @Test
    public void testLinkedListCanBeCleared() {
        list.add(10);
        list.add(20);
        list.add(30);

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }
}
