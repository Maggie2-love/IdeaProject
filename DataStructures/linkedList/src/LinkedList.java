import org.w3c.dom.Node;

public class LinkedList {
    private Node head;
    int size = 0;

    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null){
            head = newNode;
        }else{
            Node current = head;
            while (current.next != null){
                current = current.next;
            }
            current.next = newNode;
        }

    }

    public int size() {
        int count = 0;
        Node current = head;

        while (current != null){
            count++;
            current = current.next;
        }
        return count;
    }

    public int get(int index ) {
        if(index < 0 || index >= size()){
            throw new IndexOutOfBoundsException();
        }
        Node current = head;
        for(int i = 0; i < index; i++){
            current = current.next;
        }
        return current.data;
    }

    public void remove(int index) {
        if(index < 0 || index >= size()){
            throw new IndexOutOfBoundsException();
        }
        if(index == 0){
            head = head.next;
            return;
        }
        Node current = head;
        for(int i = 0; i < index - 1; i++){
            current = current.next;

        }
        current.next = current.next.next;
    }

    public boolean contains(int value) {
        Node current = head;

        while(current != null){
            if(current.data == value){
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data) {
        add(data);
    }

    public void removeFirst() {
        remove(0);
    }

    public void removeLast() {
        remove(size()-1);
    }

    public void clear() {
        head = null;
    }

    private class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
        }
    }
    public boolean isEmpty() {
        return head == null;
    }
}
