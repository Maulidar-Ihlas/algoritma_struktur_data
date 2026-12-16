public class SinglyLinkedList {
    private static class Node {
        int data;
        Node next;

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node head;
    private Node tail;

    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public void insertAtFirst(int data) {
        Node newNode = new Node(data, head);
        head = newNode;

        if(tail == null) {
            tail = newNode;
        }
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data, null);

        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    public void printList() {
        if (head == null) {
            System.out.println("Linked List Kosong");
            return;
        }

        for (Node current = head; current != null; current = current.next) {
            System.out.print(current.data + " -> ");
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtFirst(10);
        list.insertAtFirst(5);
        list.insertAtEnd(40);

        System.out.print("Hasil akhir: ");
        list.printList();
    }
}