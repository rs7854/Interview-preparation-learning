package CodingQuestions.Queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class StackImplementationUsingQueue<T> {


    Queue<T> queue;

    StackImplementationUsingQueue() {
        queue = new ArrayDeque<>();
    }

    boolean empty() {
        return queue.isEmpty();
    }

    int size() {
        return queue.size();
    }

    void push(T data) {
        queue.add(data);
    }

    T pop() {
        if (empty()) throw new RuntimeException("Stack is Empty");
        shiftQueue();
        return queue.remove();
    }

    T peek() {
        if (empty()) throw new RuntimeException("Stack is Empty");
        shiftQueue(); // rotate so last pushed element comes to front
        T top = queue.peek();
        queue.add(queue.remove()); // put it back to maintain order
        return top;
    }

    private void shiftQueue() {
        int rotations = queue.size() - 1;
        for (int i = 0; i < rotations; i++) {
            queue.add(queue.remove());
        }
    }


    void printStack() {
        System.out.println(queue);
    }


    public static void main(String[] args) {
        StackImplementationUsingQueue<Integer> stack = new StackImplementationUsingQueue<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.peek()); // 30
        System.out.println("Popped: " + stack.pop());       // 30
        System.out.println("Size: " + stack.size());        // 2

        stack.printStack(); // [10, 20]
    }


}
