package DSALearning.BinaryTrees;

import java.util.Stack;

public class ConstructBT<T> {

    static class Pair<T> {
        Node<T> node;
        int state;

        Pair(Node<T> node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public Node<T> constructBT(T[] arr) {

        // Edge case
        if (arr == null || arr.length == 0 || arr[0] == null)
            return null;

        Node<T> rootNode = new Node<>(arr[0], null, null);

        Stack<Pair<T>> st = new Stack<>();
        st.push(new Pair<>(rootNode, 1));


        int idx = 1;  // IMPORTANT: start from 1
        while (!st.isEmpty() && idx < arr.length) {
            Pair<T> top = st.peek();
            if (top.state == 1) {
                // Process left child
                if (arr[idx] != null) {
                    top.node.left = new Node<>(arr[idx], null, null);
                    st.push(new Pair<>(top.node.left, 1));
                }
                top.state++;
                idx++;
            }
            else if (top.state == 2) {
                // Process right child
                if (arr[idx] != null) {
                    top.node.right = new Node<>(arr[idx], null, null);
                    st.push(new Pair<>(top.node.right, 1));
                }
                top.state++;
                idx++;
            }
            else {
                // Both children processed
                st.pop();
            }
        }

        return rootNode;

    }

    public static <T> void display(Node<T> root) {
        if (root == null) return;

        String left = (root.left == null) ? "." : root.left.data.toString();
        String right = (root.right == null) ? "." : root.right.data.toString();

        System.out.println(left + " -> " + root.data + " <- " + right);

        display(root.left);
        display(root.right);
    }

    public static void main(String[] args) {

        Integer[] arr = {50, 25, 12, null, null, 37, 30, null, null, null, 75, 62, null, 70, null, null, 87, null, null};

        ConstructBT<Integer> constructBT = new ConstructBT<>();
        Node<Integer> root = constructBT.constructBT(arr);
        display(root);

    }
}
