public class DoublyLinkedList {
    private static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data, Node prev, Node next) {
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }

    private Node head;
    private Node tail;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null; 
    }

    public void insertAtFirst(int data) {
        Node newNode = new Node(data, null, head);

        if(head != null) {
            head.prev = newNode;
        } else {
            tail = newNode;
        }

        head = newNode;
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data, tail, null);

        if(tail != null) {
            tail.next = newNode;
        } else {
            head = newNode;
        }

        tail = newNode;
    }

    public void printForward() {
        if (head == null) {
            System.out.println("Linked List Kosong");
            return;
        }

        System.out.print("Maju   : null <- ");
        for (Node current = head; current != null; current = current.next) {
            System.out.print(current.data + (current.next != null ? " <-> " : " -> "));
        }
        System.out.println("null");
    }

    public void printBackward() {
        if(tail == null) {
            System.out.println("Linked List Kosong");
            return;
        }

        System.out.print("Mundur : null <- ");
        for(Node current = tail; current != null; current = current.prev) {
            System.out.print(current.data + (current.prev != null ? " <-> " : " -> "));
        }
        System.out.println("null");
    }

     public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtFirst(10);
        list.insertAtFirst(5);
        list.insertAtEnd(40);

        list.printForward();
        list.printBackward();
    }
}
