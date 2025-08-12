package LinkedList;

class circDubNode {
    int data;
    circDubNode next, prev;

    public circDubNode(int data) { // constructor with data
        this.data = data;
        this.next = this.prev = null;
    }
}

class circDubMethods {
    static circDubNode head, tail;

    // Insert at beginning
    public static void insertAtBeg(int data) {
        circDubNode node = new circDubNode(data);
        if (head == null) { // first node
            head = tail = node;
            head.next = head; // circular
            head.prev = head; // circular
        } else {
            node.next = head;
            node.prev = tail;
            head.prev = node;
            tail.next = node;
            head = node;
        }
    }

    // Insert at end
    public static void insertAtEnd(int data) {
        circDubNode node = new circDubNode(data);
        if (head == null) {
            head = tail = node;
            head.next = head;
            head.prev = head;
        } else {
            node.prev = tail;
            node.next = head;
            tail.next = node;
            head.prev = node;
            tail = node;
        }
    }

    // Display list forward
    public static void displayForward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        circDubNode temp = head;
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);
        System.out.println();
    }

    // Display list backward
    public static void displayBackward() {
        if (tail == null) {
            System.out.println("List is empty");
            return;
        }
        circDubNode temp = tail;
        do {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        } while (temp != tail);
        System.out.println();
    }
}

public class CircDoubList extends circDubMethods {
    public static void main(String[] args) {
        insertAtBeg(10);
        insertAtBeg(20);
        insertAtEnd(5);
        insertAtEnd(1);

        System.out.println("Forward Traversal:");
        displayForward();

        System.out.println("Backward Traversal:");
        displayBackward();
    }
}
