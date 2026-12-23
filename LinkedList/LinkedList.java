package LinkedList;

public class LinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    void insert(int data) {

        Node newNode = new Node(data);

        // If list is empty
        if (head == null) {
            head = newNode;
            return;
        }

        // Go to last node
        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        // Connect last node to new node
        current.next = newNode;
    }

    void printList() {
        Node current = head;

        while (current != null) {
            System.out.println(current.data);
            System.out.println(current.next);
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        LinkedList list = new LinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        list.printList();
    }
}
