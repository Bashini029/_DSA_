
public class CircularDoublyLinkedList {

    private static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private int size;

    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            head.next = head;
            head.prev = head;
        } else {
            Node tail = head.prev;

            newNode.next = head;
            newNode.prev = tail;

            tail.next = newNode;
            head.prev = newNode;

            head = newNode;
        }

        size++;
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            head.next = head;
            head.prev = head;
        } else {
            Node tail = head.prev;

            newNode.next = head;
            newNode.prev = tail;

            tail.next = newNode;
            head.prev = newNode;
        }

        size++;
    }

    public void delete(int data) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {
            if (current.data == data) {

                if (size == 1) {
                    head = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;

                    if (current == head) {
                        head = current.next;
                    }
                }

                size--;
                return;
            }

            current = current.next;

        } while (current != head);

        System.out.println("Element not found");
    }

    public boolean search(int data) {
        if (head == null) {
            return false;
        }

        Node current = head;

        do {
            if (current.data == data) {
                return true;
            }

            current = current.next;

        } while (current != head);

        return false;
    }

    public void displayForward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        System.out.print("Forward: ");

        do {
            System.out.print(current.data + " <-> ");
            current = current.next;
        } while (current != head);

        System.out.println("(back to head)");
    }

    public void displayBackward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head.prev;

        System.out.print("Backward: ");

        do {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        } while (current != head.prev);

        System.out.println("(back to tail)");
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public static void main(String[] args) {

        CircularDoublyLinkedList list =
                new CircularDoublyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        list.displayForward();
        list.displayBackward();

        list.insertAtBeginning(5);
        list.displayForward();

        list.delete(20);
        list.displayForward();

        System.out.println("Search 30: " + list.search(30));
        System.out.println("List Size: " + list.size());
    }
}
