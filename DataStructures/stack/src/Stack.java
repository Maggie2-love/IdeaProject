
public class Stack {

    private int numberOfElement;
    private String[] elements;

    public Stack(int stackSize) {
        elements = new String[stackSize];
    }

    public boolean isEmpty() {
        return numberOfElement == 0;
    }

    public void push(String element) {
        if (numberOfElement == elements.length) {
            throw new IllegalStateException("almost");
        }

        elements[numberOfElement] = element;
        numberOfElement++;
    }

    public String pop() {
        if (isEmpty()) {
            throw new IllegalStateException("invalid");
        }

        return elements[--numberOfElement];
    }

    public String peek() {
        if (isEmpty()) {
            throw new IllegalStateException("absent");
        }

        return elements[numberOfElement - 1];
    }

    public int size() {
        return numberOfElement;
    }
}