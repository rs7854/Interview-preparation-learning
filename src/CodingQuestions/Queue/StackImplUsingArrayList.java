package CodingQuestions.Queue;

import java.util.ArrayList;

public class StackImplUsingArrayList<T> {


    private final ArrayList<T> list;

    StackImplUsingArrayList() {
        list = new ArrayList<>();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }

    public void push(T data) {
        list.add(data);
    }

    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return list.remove(size() - 1);
    }

    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return list.get(size() - 1);
    }



    public void printStack() {
        System.out.println(list);
    }


    // Main method to test
    public static void main(String[] args) {
        StackImplUsingArrayList<Integer> stack = new StackImplUsingArrayList<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.peek()); // 30
        System.out.println("Popped: " + stack.pop());       // 30
        System.out.println("Size: " + stack.size());        // 2

        stack.printStack(); // [10, 20]
    }


}
