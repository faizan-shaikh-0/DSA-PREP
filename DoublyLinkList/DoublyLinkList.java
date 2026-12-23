package DoublyLinkList;


// Definition for singly-linked list




public class DoublyLinkList {
    
    class ListNode {
    int val;
    ListNode next;
     ListNode prev;


    ListNode() {}

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next , ListNode prev) {
        this.val = val;
        this.next = next;
        this.prev =prev;
    }
}


    ListNode head ;

 public void insertAtBeginning(int data) {
        ListNode newNode = new ListNode(data);
             newNode.next = head;

             if(head!=null){
                head.prev=newNode;
             }
     head = newNode;

   }
   public void insertAtEnd(int data) {
                ListNode newNode = new ListNode(data);

            if(head==null){
                head=newNode;
                return;
            }
            ListNode current = head;
            while(current.next !=null){
                current= current.next;
            }
            current.next = newNode;
            current.prev= current;


   }
       void printList() {
        ListNode current = head;

        while (current != null) {
            System.out.println(current.val);
            // System.out.println(current.next);
            current = current.next;
        }
        // System.out.println("null");
    }


   public static void main (String args[]){
        DoublyLinkList l1= new  DoublyLinkList();

            l1.insertAtBeginning(20);
            l1.insertAtEnd(40);

            l1.printList();

   }

    
    
}
