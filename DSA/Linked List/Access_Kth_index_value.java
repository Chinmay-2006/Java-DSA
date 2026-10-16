import java.util.*;
class Node{
    int data;
    Node next;
    // constructor
    Node(int data){
        this.data = data;
        this.next = null; // saved next node address
    }
}
    public class Access_Kth_index_value{
        public static int kIndex_value(Node head, int k){
            Node temp = head;
            for(int i = 0; temp != null; i++){
                if(k < 0)
                    return -1;
                if(k == i){
                    return temp.data; // it sends that index value
                }
                temp = temp.next;
            }
            return -1;
        }
        public static void main(String args[]){
            // creating a linked list
            Node head = new Node(1);
            head.next = new Node(2);
            head.next.next = new Node(11);
            head.next.next.next = new Node(12);

            int x = 2;
            System.out.println(kIndex_value(head, x));

            int y = 12;
            System.out.println(kIndex_value(head, y));
        }
    }
