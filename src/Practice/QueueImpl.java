package Practice;

import java.util.Stack;

public class QueueImpl<T> {

    Stack<T> stack_in = new Stack<>();
    Stack<T> stack_out = new Stack<>();

    public int size(){
        return stack_in.size() + stack_out.size();
    }

    public boolean isEmpty(){
        return stack_in.isEmpty() && stack_out.isEmpty();
    }

    void enqueue(T data){
        stack_in.push(data);
    }

    T peek(){
        if(stack_out.isEmpty()){
            throw new RuntimeException();
        }
        shiftStacks();
        return stack_out.peek();
    }

    T dequeue(){
        if(stack_out.isEmpty()){
            throw new RuntimeException();
        }
        shiftStacks();
        return stack_out.pop();
    }

    void shiftStacks(){
        if(stack_out.isEmpty()){
            while (!stack_in.isEmpty()){
                stack_out.push(stack_in.pop());
            }
        }
    }



}
