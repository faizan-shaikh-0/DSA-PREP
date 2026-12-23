// Definition for singly-linked list
class ListNode {
    int val;
    ListNode next;

    ListNode() {}

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class ReverseLinkedList {

    // You will write the reverse logic here
    public ListNode reverseList(ListNode head) {

        // YOUR CODE HERE
   
        return null;
    }

    // Helper method to print linked list
    public static void printList(ListNode head) {
        ListNode current = head;

        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        // Create: 1 -> 2 -> 3 -> 4 -> 5 -> null
        ListNode head = new ListNode(
            1,
            new ListNode(
                2,
                new ListNode(
                    3,
                    new ListNode(
                        4,
                        new ListNode(5)
                    )
                )
            )
        );

        ReverseLinkedList reverse = new ReverseLinkedList();

        System.out.println("Before reverse:");
        printList(head);

        ListNode reversedHead = reverse.reverseList(head);

        System.out.println("After reverse:");
        printList(reversedHead);
    }
}