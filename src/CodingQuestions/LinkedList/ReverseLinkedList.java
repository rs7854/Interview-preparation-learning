package CodingQuestions.LinkedList;

public class ReverseLinkedList {


    public static Node reverse(Node head){
        Node prev = null;
        Node curr = head;
        Node nxt = null;

        while(curr!=null){
            nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;

        }
        return prev;
    }

    static Node reverseRecursive(Node head) {
        // Base case: empty list or last node
        if (head == null || head.next == null) {
            return head;
        }

        // Recurse until the end
        Node newHead = reverseRecursive(head.next);

        // Reverse the current pointer
        head.next.next = head;
        head.next = null;

        return newHead;
    }


    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);

        printLinkedList(head);
        Node temp = reverseRecursive(head);
        printLinkedList(temp);


    }

    public static void printLinkedList(Node head){

        Node temp = head;
        while(temp!=null){
            if(temp.next==null){
                System.out.print(temp.data);
            }else{
                System.out.print(temp.data + " -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }


}
