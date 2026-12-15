import org.junit.Test;

import static org.junit.Assert.*;

public class QueueTest {
    @Test
    public void TestThatQueueIsEmpty(){
        Queue queue = new Queue();
        assertTrue(queue.isEmpty());
    }
    @Test
    public void testEnqueue(){
        Queue queue = new Queue();
        queue.enqueue(10);
        assertFalse(queue.isEmpty());
    }
    @Test
    public void testQueueSize(){
        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        assertEquals(4, queue.size());

    }
    @Test
    public void testDequeue(){
        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        assertEquals(10,queue.dequeue());
        assertEquals(3, queue.size());
}
@Test
    public void testPeek() {
        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        assertEquals(10, queue.peek());
        assertEquals(4, queue.size());

}
@Test
    public void testQueueIsFull() {
        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        assertTrue(queue.isFull());
    }


}
