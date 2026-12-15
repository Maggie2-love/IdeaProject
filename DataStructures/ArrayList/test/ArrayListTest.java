import org.junit.Test;

import static org.junit.Assert.*;

public class ArrayListTest {
    @Test
    public void testArrayListIsEmpty(){
        ArrayList list = new ArrayList();
        assertTrue(list.isEmpty());

    }
    @Test
    public void testThatArrayIsNotEmptyWhenAdding(){
        ArrayList list = new ArrayList();
        list.add(10);
        assertFalse(list.isEmpty());

    }
    @Test
    public void testArrayListSize(){
        ArrayList list = new ArrayList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        assertEquals(4, list.size());
    }

@Test
    public void testGetElement(){
        ArrayList list = new ArrayList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        assertEquals(30, list.get(2));

}
@Test
    public void testSetElement(){
        ArrayList list = new ArrayList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list.set(2, 60);

        assertEquals(60, list.get(2));
        assertEquals(4, list.size());
}
@Test
    public void testRemoveElement(){
        ArrayList list = new ArrayList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list.remove(2);

        assertEquals(40, list.get(2));
        assertEquals(3, list.size());

    }
    @Test
    public void testContainsElement(){
        ArrayList list = new ArrayList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        assertTrue(list.contain(40));
        assertFalse(list.contain(70));
    }
    @Test
    public void testClearArrayList(){
        ArrayList list = new ArrayList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list.clear();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

}
