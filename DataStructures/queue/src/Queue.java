import java.util.NoSuchElementException;

public class Queue {
    private final int[] elements = new int[5];
    int size = 0;

    public boolean isEmpty() {
        return size == 0;
    }

    public void enqueue(int value) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }
        elements[size] = value;
        size++;
    }

    public int size() {
        return size;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        int value = elements[0];
        for (int index = 1; index < size - 1; index++) {
            elements[index] = elements[index + 1];
        }
        size--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return elements[0];
    }

    public boolean isFull() {
        return size == elements.length;
    }
}
