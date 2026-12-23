// Defines that this class belongs to the "LinkedList" package
package LinkedList;



// Defines the LinkedList1 class
public class LinkedList1 {

    // static means Node belongs to the LinkedList1 class,
    // so we don't need a LinkedList1 object to create a Node.
    static class Node {

        // Stores the actual value/data of this node
        int data;

        // Stores a reference to the NEXT Node object
        // Node is the type, and next is the reference variable.
        Node next;

        // Constructor of Node
        // It runs whenever we create: new Node(data)
        Node(int data) {

            // "this.data" means the data variable of the current Node object
            // "data" means the value received by the constructor
            this.data = data;

            // Initially this node doesn't point to another node
            // Therefore next is null
            this.next = null;
        }
    }

    // head stores the reference/address of the FIRST node
    // Initially Java gives it the value null
    Node head;


    // Method used to insert a new node at the END of the linked list
    void insert(int data) {

        // Create a new Node object
        // Example: insert(10) creates a Node containing 10
        Node newNode = new Node(data);


        // Check whether the linked list is empty
        // If head == null, there is currently no first node
        if (head == null) {

            // Make the new node the first node
            // head now points to newNode
            head = newNode;

            // Stop this method
            return;
        }


        // Create a temporary reference variable
        // current initially points to the first node
        Node current = head;


        // Keep moving until current reaches the LAST node
        //
        // current.next != null means:
        // "There is another node after current"
        while (current.next != null) {

            // Move current to the next node
            current = current.next;
        }


        // current is now the LAST node
        //
        // Connect the last node to the newly created node
        current.next = newNode;
    }


    // Method used to print all nodes
    void printList() {

        // Create a temporary reference
        // Start from the first node
        Node current = head;


        // Continue until current becomes null
        //
        // null means there is no next node
        while (current != null) {

            // Print the data stored inside the current node
            System.out.println(current.data);

            // Print the reference stored in current.next
            //
            // If it points to another object, Java's default
            // toString() representation will be printed.
            // If there is no next node, it prints "null".
            System.out.println(current.next);


            // Move current to the next node
            current = current.next;
        }

        // You commented this line, so it won't execute
        // System.out.println("null");
    }


    // Program execution starts here
    // main() is static so Java can call it without creating
    // a LinkedList1 object first.
    public static void main(String[] args) {


        // Create a LinkedList1 object
        //
        // "list" is a reference variable pointing to this object
        LinkedList1 list = new LinkedList1();


        // Create Node containing 10
        // Since the list is empty:
        // head -> Node(10)
        list.insert(10);


        // Create Node containing 20
        // It gets attached after Node(10)
        //
        // head -> 10 -> 20
        list.insert(20);


        // Create Node containing 30
        //
        // head -> 10 -> 20 -> 30
        list.insert(30);


        // Create Node containing 40
        //
        // head -> 10 -> 20 -> 30 -> 40
        list.insert(40);


        // Call printList() to traverse and print
        // every node in the linked list
        list.printList();
    }
}