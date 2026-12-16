public class CircualrLinkedList {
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

    public CircualrLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public void insertAtFirst(int data) {
        Node newNode = new Node(data, null);

        if (head == null) {
            newNode.next = newNode;
            head = newNode;
            tail = newNode;
            return;
        }

        newNode.next = head;
        tail.next = newNode;
        head = newNode;
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data, null);

        if (head == null) {
            newNode.next = newNode;
            head = newNode;
            tail = newNode;
            return;
        }

        newNode.next = head;
        tail.next = newNode;
        tail = newNode;
    }

    public void printList() {
        if (head == null) {
            System.out.println("Circular Linked List Kosong");
            return;
        }

        Node current = head;
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);
        System.out.println("(kembali ke head: " + head.data + ")");
    }

    public static void main(String[] args) {
        CircualrLinkedList list = new CircualrLinkedList();

        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtFirst(10);
        list.insertAtFirst(5);
        list.insertAtEnd(40);

        System.out.print("Hasil akhir: ");
        list.printList();
    }
}
