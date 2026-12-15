public class Set {
    private int[] elements = new int[10];
    private int count;

    public boolean isEmpty() {
        return count == 0;
    }

    public void add(int data) {

            if (contains(data)) {
                return;
            }
        elements[count++] = data;
        }



    public int size() {
        return count;
    }

    public boolean contains(int data) {
        for (int i = 0; i < count; i++) {
            if (elements[i] == data) {
                return true;
            }
        }
        return false;
    }

    public void remove(int data) {
        for (int i = 0; i < count; i++) {
            if (elements[i] == data) {

                for (int j = i; j < count-1; j++) {
                    elements[j] = elements[j + 1];

                }
                count--;
                elements[count] = 0;
                return;
            }
        }
    }

    public void clear() {
        elements = new int[10];
        count = 0;
    }
}
