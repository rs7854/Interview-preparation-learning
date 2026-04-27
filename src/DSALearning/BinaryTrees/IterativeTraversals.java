package DSALearning.BinaryTrees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class IterativeTraversals<T> {

    // inside your IterativeTraversals class (or any utility class)

    public static class Pair<T> {
        Node<T> node;
        int state;

        Pair(Node<T> node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    /**
     * Iterative single-pass traversal that produces Preorder, Inorder and Postorder
     * using a stack + state machine (state = 1 → pre, 2 → in, 3+ → post).
     * <p>
     * Time Complexity: O(n) — each node is pushed/popped constant times.
     * Space Complexity: O(h) — stack size (h = tree height) + O(n) for result lists.
     */
    public static <T> void iterativeTraversal(Node<T> node) {
        if (node == null) return;

        Stack<Pair<T>> st = new Stack<>();
        st.push(new Pair<>(node, 1));

        ArrayList<T> pre = new ArrayList<>();
        ArrayList<T> in = new ArrayList<>();
        ArrayList<T> post = new ArrayList<>();

        while (!st.isEmpty()) {
            Pair<T> top = st.peek();

            if (top.state == 1) {                       // PREORDER
                pre.add(top.node.data);
                top.state++;

                if (top.node.left != null)
                    st.push(new Pair<>(top.node.left, 1));

            } else if (top.state == 2) {                // INORDER
                in.add(top.node.data);
                top.state++;

                if (top.node.right != null)
                    st.push(new Pair<>(top.node.right, 1));

            } else {                                    // POSTORDER
                post.add(top.node.data);
                st.pop();
            }
        }

        // print or return results — printing for parity with your original method
        System.out.println("Pre:  " + pre);
        System.out.println("In:   " + in);
        System.out.println("Post: " + post);
    }

    //Root → Left → Right

    // -------------------------------------------------------------
    // 2) ITERATIVE PREORDER TRAVERSAL
    // -------------------------------------------------------------
    // Time Complexity:  O(N)
    // Space Complexity: O(H)
    public static <T> void preOrderTraversal(Node<T> node, ArrayList<T> pre) {
        if (node == null) return;

        Stack<Node<T>> st = new Stack<>();
        st.push(node);

        while (!st.isEmpty()) {
            Node<T> cur = st.pop();
            pre.add(cur.data);

            // Push right first so left is processed earlier
            if (cur.right != null) st.push(cur.right);
            if (cur.left != null) st.push(cur.left);
        }
    }

    /*
        1. Keep pushing left nodes into the stack.
        2. When no more left:
           pop from stack → this is the inorder visit!
        3. Move to right subtree.
        4. Repeat.
        Left → Root → Right
     */

    // -------------------------------------------------------------
    // 3) ITERATIVE INORDER TRAVERSAL
    // -------------------------------------------------------------
    // Time Complexity:  O(N)
    // Space Complexity: O(H)
    public static <T> void inOrderTraversal(Node<T> node, ArrayList<T> inorder) {
        Stack<Node<T>> st = new Stack<>();
        Node<T> curr = node;

        while (curr != null || !st.isEmpty()) {

            while (curr != null || !st.isEmpty()) {

                // 1️⃣ Go as left as possible
                while (curr != null) {
                    st.push(curr);
                    curr = curr.left;
                }

                // 2️⃣ No more left → process node
                curr = st.pop();
                inorder.add(curr.data);

                // 3️⃣ Now go right
                curr = curr.right;
            }
        }
    }

    /*
  ✔️ Logic:
      Push root into stack1
      Pop from stack1 → push into stack2
      Push its left & right children into stack1
      Continue until stack1 empty
      Finally pop everything from stack2 — that is postorder!

  ✔️ Why this works?
      Because stack2 reverses the order of Root → Right → Left into Left → Right → Root, which is exactly postorder.
   */
    public static <T> List<T> iterativePostorderTwoStacks(Node<T> root) {
        List<T> postorder = new ArrayList<>();
        if (root == null) return postorder;

        Stack<Node<T>> st1 = new Stack<>();
        Stack<Node<T>> st2 = new Stack<>();

        st1.push(root);

        while (!st1.isEmpty()) {
            Node<T> curr = st1.pop();
            st2.push(curr);

            if (curr.left != null) st1.push(curr.left);
            if (curr.right != null) st1.push(curr.right);
        }

        while (!st2.isEmpty()) {
            postorder.add(st2.pop().data);
        }

        return postorder;
    }

    // -------------------------------------------------------------
    // 4) ITERATIVE POSTORDER TRAVERSAL  (Single Stack)
    // -------------------------------------------------------------
    //    1. Go left as much as possible (push nodes)
    //    2. Peek top:
    //      - If right child exists & not processed → go right
    //      - Else → process top (this is postorder)
    // Time Complexity:  O(N)
    // Space Complexity: O(H)
    public static <T> void postOrderTraversal(Node<T> root, ArrayList<T> postorder) {

        if (root == null) return;

        Stack<Node<T>> st = new Stack<>();
        Node<T> curr = root;
        Node<T> lastVisited = null;

        while (curr != null || !st.isEmpty()) {

            // 1️⃣ Go Left
            while (curr != null) {
                st.push(curr);
                curr = curr.left;
            }

            Node<T> peek = st.peek();

            // 2️⃣ If right child exists and not processed → go right
            if (peek.right != null && lastVisited != peek.right) {
                curr = peek.right;

            } else {
                // 3️⃣ Process node
                postorder.add(peek.data);
                lastVisited = st.pop();
            }
        }
    }





    // -------------------------------------------------------------
    // MAIN for testing
    // -------------------------------------------------------------
    public static void main(String[] args) {

        Integer[] arr = {
                50, 25, 12, null, null, 37, 30, null, null, null,
                75, 62, null, 70, null, null, 87, null, null
        };

        ConstructBT<Integer> constructBT = new ConstructBT<>();
        Node<Integer> root = constructBT.constructBT(arr);

        ArrayList<Integer> preOrder = new ArrayList<>();
        ArrayList<Integer> inOrder = new ArrayList<>();
        ArrayList<Integer> postOrder = new ArrayList<>();

        preOrderTraversal(root, preOrder);
        inOrderTraversal(root, inOrder);
        postOrderTraversal(root, postOrder);

        System.out.println("\nSeparate Traversals:");
        System.out.println("Preorder : " + preOrder);
        System.out.println("Inorder  : " + inOrder);
        System.out.println("Postorder: " + postOrder);

        System.out.println("\nYour Combined Traversal:");
        iterativeTraversal(root);
    }
}
