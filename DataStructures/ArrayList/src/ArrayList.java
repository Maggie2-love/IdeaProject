
public class ArrayList {
    private int[] elements = new int[5];
    int size = 0;


    public boolean isEmpty() {
        return size == 0;
    }

    public void add(int value) {
        elements[size] = value;
        size++;
    }

    public int size() {
        return size;

    }

    public int get(int index) {
        return elements[index];

    }

    public void set(int index, int value) {
        elements[index] = value;
    }

    public void remove(int index) {
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        size--;
    }

    public boolean contain(int value) {
        for (int i = 0; i < size; i++) {
            if (elements[i] == value) {
                return true;
            }
        }
            return false;

    }

    public void clear() {
        size = 0;
    }
}



