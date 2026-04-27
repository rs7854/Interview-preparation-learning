package CodingQuestions.LinkedList;

import java.util.HashSet;
import java.util.Set;

public class DetectLoopLinkedList{


    public static boolean detectLoopV1(Node<Integer> head) {

        Set<Node<Integer>> visited = new HashSet<>();
        Node current = head;

        while (current != null) {
            if (visited.contains(current)) {
                return true;
            }
            visited.add(current);
            current = current.next;
        }

        return false;
    }
    public static boolean detectLoopV2(Node<Integer> head) {

        Node<Integer> slow = head;
        Node<Integer> fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }


        return false;
    }

    public static void main(String[] args) {
        // Sample test case: 1 -> 2 -> 3 -> 4 -> 5
        Node<Integer> head = new Node<>(1);
        head.next = new Node<>(2);
        head.next.next = new Node<>(3);
        head.next.next.next = new Node<>(4);
        head.next.next.next.next = new Node<>(5);

        // Manually create a loop: 5 → 3
        head.next.next.next.next.next = head.next.next;

        boolean hasLoop1 = detectLoopV1(head);
        boolean hasLoop2 = detectLoopV2(head);
        System.out.println("Loop detected V1: " + hasLoop1);
        System.out.println("Loop detected V2: " + hasLoop2);
    }
}
