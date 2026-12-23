// 1. Define the Node blueprint
class Node {
  constructor(value) {
    this.value = value; // Holds the actual data
    this.next = null;   // Reference to the next node, defaults to null
  }
}

// 2. Define the LinkedList wrapper
class LinkedList {
  constructor() {
    this.head = null;   // The start of the list
    this.size = 0;      // Keeps track of the total elements
  }

  // Add a node to the end of the list (O(n) time complexity)
  append(value) {
    const newNode = new Node(value);

    if (!this.head) {
      this.head = newNode;
    } else {
      let current = this.head;
      while (current.next !== null) {
        current = current.next;
      }
      current.next = newNode;
    }
    this.size++;
  }

  // Add a node to the beginning of the list (O(1) time complexity)
  prepend(value) {
    const newNode = new Node(value);
    newNode.next = this.head;
    this.head = newNode;
    this.size++;
  }

  // Remove the first occurrence of a value
  delete(value) {
    if (!this.head) return false;

    // If the head node itself needs to be removed
    if (this.head.value === value) {
      this.head = this.head.next;
      this.size--;
      return true;
    }
        let current = this.head;
    while (current.next !== null) {
      if (current.next.value === value) {
        current.next = current.next.next; // Bypass the deleted node
        this.size--;
        return true;
      }
      current = current.next;
    }
    return false; // Value not found
  }

  // Helper method to visually print the list
  printList() {
    let current = this.head;
    const values = [];
    while (current) {
      values.push(current.value);
      current = current.next;
    }
    console.log(values.join(" -> ") + " -> null");
  }
}


const list = new LinkedList();

list.append(10);
list.append(20);
list.prepend(5);   // Adds 5 to the start
list.printList();
