import java.util.*;
class Node{
    int data;
    Node next;
    // constructor
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class Insertion_of_Node{
    public static Node insertAt(int data, int i, Node head){
        // if insertion at start
        if(i == 0){
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
            return head;
        } else{
            Node newNode = new Node(data);
            Node temp = head;
            for(int j = 0; j < i - 1; j++){ // goes to i-1 index
                temp = temp.next;
            }
            // connect new node to next node address
            newNode.next = temp.next;
            // connect temp node to newNode address
            temp.next = newNode;

            return head;
        }
    }

    public static void main(String args[]){
        // creating a node
        Node head = new Node(10);
        head.next = new Node(6);
        head.next.next = new Node(4);
        head.next.next.next = new Node(8);
        head.next.next.next.next = new Node(9);

        int data = 60;
        int index = 5;

        insertAt(data, index, head);

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}