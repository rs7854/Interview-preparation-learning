package CodingQuestions.Queue;

import java.util.Stack;

public class QueueImplUsingStack<T> {

    private final Stack<T> stack_in;
    private final Stack<T> stack_out;

    QueueImplUsingStack(){
        stack_in = new Stack<>();
        stack_out = new Stack<>();
    }

    boolean isEmpty(){
        return stack_in.isEmpty() && stack_out.isEmpty();
    }

    // Size of the queue
    public int size() {
        return stack_in.size() + stack_out.size();
    }

    // Enqueue operation (O(1))
    void enqueue(T data){
        stack_in.push(data);
    }

    // Dequeue operation (Amortized O(1), Worst O(n))
    public T dequeue(){
        if (isEmpty()) throw new RuntimeException("Queue is empty");
        shiftStacks();
        return stack_out.pop();
    }

    // Peek operation (Amortized O(1), Worst O(n))
    public T peek(){
        if(isEmpty()) throw new RuntimeException("Queue is empty");
        shiftStacks();
        return stack_out.peek();
    }

    // Helper to transfer elements from stack1 to stack2
    private void shiftStacks(){
        if(stack_out.isEmpty()){
            while(!stack_in.isEmpty()){
                stack_out.push(stack_in.pop());
            }
        }

    }






    public static void main(String[] args) {

        QueueImplUsingStack<Integer> q = new QueueImplUsingStack<>();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println(q.dequeue()); // 10
        q.enqueue(40);
        System.out.println(q.peek());    // 20
        System.out.println(q.dequeue()); // 20
        System.out.println(q.dequeue()); // 30
        System.out.println(q.dequeue()); // 40



    }


}
