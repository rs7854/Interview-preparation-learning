package CodingQuestions.LinkedList;

import static CodingQuestions.LinkedList.ReverseLinkedList.printLinkedList;

public class Practice {

    //  1. Reverse Linked List (Recursive and Non-Recursive)

    static Node reverseRecursive(Node<Integer> head){

        if(head==null || head.next==null) return head;

       Node newHead =  reverseRecursion(head.next);
       head.next.next = newHead;
       head.next = null;


       return newHead;

    }

    static Node reverse(Node head){

        Node curr = head;
        Node nxt = null;
        Node prv = null;

        while (curr!=null){
            nxt = curr.next;
            curr.next = prv;
            prv = curr;
            curr = nxt;
        }

        return prv;

    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);

        printLinkedList(head);
        Node temp = reverse(head);
        printLinkedList(temp);



    }

    static Node reverseRecursion(Node head){

        if(head==null || head.next==null) return head;
        Node newHead = ReverseLinkedList.reverseRecursive(head.next);

        head.next.next = head;
        head.next = null;
        return newHead;
    }





}
