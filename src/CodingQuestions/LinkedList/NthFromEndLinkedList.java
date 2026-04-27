package CodingQuestions.LinkedList;

public class NthFromEndLinkedList {

    //calculate length of list (L - (n + 1))

    public static int getNthFromEndV1(Node head, int n) {
        // Return the n-th node from the end of the list

        Node temp = reverseLinkedList(head);
        int i=1;
        while(i< n && temp!=null){
            temp = temp.next;
            i++;
        }

        if(temp!=null) return (int) temp.data;
        return -1;
    }

    public static int getNthFromEndV2(Node head, int n) {

        Node first = head;
        Node second = head;

        int i = 0;
        while(i<n){
            if (first == null) return -1; // n is more than length
            first = first.next;
            i++;
        }


        // Move both pointers together until first reaches end
        while (first != null) {
            first = first.next;
            second = second.next;
        }

        return (second != null) ? (int) second.data : -1;

    }

    public static void main(String[] args) {
        // Create a sample linked list: 10 -> 20 -> 30 -> 40 -> 50
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);

        int n = 2; // Should return 40 (2nd node from end)

//        printLinkedList(head);
//        System.out.println();
//        printLinkedList(reverseLinkedList(head));


        int r2 = getNthFromEndV2(head, n);
        int r1 = getNthFromEndV1(head, n);
        System.out.println("V1 The " + n + "-th node from end is: " + r1);
        System.out.println("V2 The " + n + "-th node from end is: " + r2);
    }

    static Node reverseLinkedList(Node head){

        Node prev = null;
        Node curr = head;
        Node next = null;

        while (curr != null) {
            next = curr.next;   // Store next node
            curr.next = prev;   // Reverse current node's pointer
            prev = curr;        // Move prev to current
            curr = next;        // Move current to next
        }

        return prev;

    }

    static void printLinkedList(Node head){

        Node temp = head;
        while(temp!=null){
            if(temp.next==null){
                System.out.print(temp.data);
            }else{
                System.out.print(temp.data + " -> ");
            }
            temp = temp.next;
        }
//        System.out.println("null");
    }
}
