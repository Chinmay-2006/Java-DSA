class Node {
    int data;
    Node next;
    // Constructor
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class searching_in_Linked_List {
    static boolean search(Node head, int x) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == x) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public static void main(String args[]) {

        // Creating the linked list: 1 -> 2 -> 11 -> 12 -> null
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(11);
        head.next.next.next = new Node(12);

        int x = 11;

        if (search(head, x)) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }
    }
}