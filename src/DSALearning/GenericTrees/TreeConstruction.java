package DSALearning.GenericTrees;

import java.util.*;

/**
 * Full corrected generic version of your class.
 * - Node<T> is generic
 * - constructGenericTree(T[] arr) is generic and accepts Integer[] or String[]
 * - areTreeSimilar accepts Node<?> so it compares structure only (types can differ)
 * - Time & Space complexity comments added above each method
 */
public class TreeConstruction {

    /*
                  10
          /        |      \
        20        30        40
      /   \    /   |   \      \
    50    60  70   80   90     100
                 /   \
               110   120
    */

    // ---------- GENERIC NODE ----------
    private static class Node<T> {
        T data;
        ArrayList<Node<T>> children = new ArrayList<>();

        Node(T data) {
            this.data = data;
        }
    }


    // ---------- CONSTRUCT GENERIC TREE USING NULL SENTINEL ----------

    /**
     * Constructs a generic tree from an array using null as sentinel.
     * Each element in array represents a node.
     * When null is encountered, it signals end of children for the last node.
     * <p>
     * Time Complexity: O(n)
     * Space Complexity: O(h) for stack (h = tree height)
     */
    public static <T> Node<T> constructGenericTree(T[] arr) {
        Stack<Node<T>> st = new Stack<>();
        Node<T> root = null;

        for (T val : arr) {
            if (val == null) {   // null is sentinel
                st.pop();
            } else {
                Node<T> t = new Node<>(val);
                if (!st.isEmpty()) st.peek().children.add(t);
                else root = t;
                st.push(t);
            }
        }

        return root;
    }

    // ---------- DISPLAY GENERIC TREE ----------

    /**
     * displayGenricTree
     * Time: O(n) visiting each node once
     * Space: O(h) recursion stack (worst O(n))
     */
    public static <T> void displayGenricTree(Node<T> root) {
        if (root == null) return;

        StringBuilder s = new StringBuilder();
        s.append(root.data).append("-> ");
        for (Node<T> child : root.children) {
            s.append(child.data).append(" ,");
        }
        s.append(".");
        System.out.println(s.toString());

        for (Node<T> child : root.children) {
            displayGenricTree(child);
        }
    }

    // ---------- SIZE ----------

    /**
     * genericTreeSize
     * Time: O(n)
     * Space: O(h) recursion stack
     */
    public static <T> int genericTreeSize(Node<T> root) {
        if (root == null) return 0;
        int tcount = 0;

        for (Node<T> child : root.children) {
            tcount += genericTreeSize(child);
        }

        return tcount + 1;
    }

    static Integer size = 0;
    static Integer max = Integer.MIN_VALUE;
    static Integer min = Integer.MAX_VALUE;
    static Integer height;

    public static <T> void genericTreeSize1(Node<Integer> root, int depth) {
        size++;
        max = Math.max(max, root.data);
        min = Math.min(min, root.data);
        height = Math.max(height, depth);

        for (Node child : root.children) {
            genericTreeSize1(child, depth + 1);
        }
    }

    // ---------- MAX NODE (Integer-specific) ----------

    /**
     * genericTreeMaxNode
     * Time: O(n)
     * Space: O(h) recursion stack
     * Note: This method is Integer-specific (requires numeric comparison).
     */
    public static int genericTreeMaxNode(Node<Integer> root) {
        if (root == null) throw new IllegalArgumentException("root is null");

        int maxNodedata = root.data;

        for (Node<Integer> child : root.children) {
            int maxNode = genericTreeMaxNode(child);
            if (maxNode > maxNodedata) {
                maxNodedata = maxNode;
            }
        }

        return maxNodedata;
    }

    // ---------- HEIGHT ----------

    /**
     * genericTreeHeight
     * Time: O(n)
     * Space: O(h) recursion stack
     * Returns height in edges (single node -> 0)
     */
    public static <T> int genericTreeHeight(Node<T> root) {
        if (root == null) return -1; // empty => -1 per this convention

        int maxHeight = -1;

        for (Node<T> child : root.children) {
            int height = genericTreeHeight(child);
            if (maxHeight < height) {
                maxHeight = height;
            }
        }

        return maxHeight + 1;
    }

    // ---------- TRAVERSAL PRINT (node/edge pre/post) ----------

    /**
     * traversalPrint
     * Time: O(n)
     * Space: O(h) recursion stack
     */
    public static <T> void traversalPrint(Node<T> root) {
        if (root == null) return;

        System.out.println("Node Pre " + root.data);

        for (Node<T> child : root.children) {
            System.out.println("Edge Pre " + root.data + "-" + child.data);
            traversalPrint(child);
            System.out.println("Edge Post " + root.data + "-" + child.data);
        }
        System.out.println("Node Post " + root.data);
    }

    // ---------- LEVEL ORDER ----------

    /**
     * levelOrderTraversal
     * Time: O(n)
     * Space: O(w) where w = max width of tree (queue size)
     */
    public static <T> void levelOrderTraversal(Node<T> node) {
        if (node == null) return;

        Queue<Node<T>> queue = new ArrayDeque<>();
        queue.add(node);

        while (queue.size() > 0) {
            node = queue.remove();
            System.out.print(node.data + " ,");

            for (Node<T> child : node.children) {
                queue.add(child);
            }
        }
        System.out.println();
    }

    // ---------- LEVEL ORDER LINEWISE (R/P/A) ----------

    /**
     * levelOrderTraversalLineWise
     * Time: O(n)
     * Space: O(w)
     */
    public static <T> void levelOrderTraversalLineWise(Node<T> node) {
        if (node == null) return;

        Queue<Node<T>> parentQueue = new ArrayDeque<>();
        parentQueue.add(node);

        Queue<Node<T>> childQueue = new ArrayDeque<>();
        while (parentQueue.size() > 0) {
            node = parentQueue.remove();
            System.out.print(node.data + ",");

            for (Node<T> child : node.children) {
                childQueue.add(child);
            }

            if (parentQueue.size() == 0) {
                parentQueue = new ArrayDeque<>(childQueue);
                childQueue = new ArrayDeque<>();
                System.out.println();
            }
        }
    }

    // ---------- LEVEL ORDER LINEWISE 2 (using size) ----------

    /**
     * levelOrderTraversalLineWise2
     * Time: O(n)
     * Space: O(w)
     */
    public static <T> void levelOrderTraversalLineWise2(Node<T> node) {
        if (node == null) return;

        Queue<Node<T>> queue = new ArrayDeque<>();
        queue.add(node);

        while (queue.size() > 0) {

            int size = queue.size();   // number of nodes in this level

            // process this level
            for (int i = 0; i < size; i++) {
                node = queue.remove();
                System.out.print(node.data + ",");

                for (Node<T> child : node.children) {
                    queue.add(child);
                }
            }

            System.out.println(); // new line after each level
        }
    }

    // ---------- reverseQueue (generic) ----------

    /**
     * reverseQueue
     * Time: O(k) where k = initial queue size
     * Space: O(k)
     */
    public static <T> Queue<Node<T>> reverseQueue(Queue<Node<T>> q) {
        Queue<Node<T>> rv = new ArrayDeque<>();
        Stack<Node<T>> st = new Stack<>();

        while (q.size() > 0) {
            st.add(q.remove());
        }

        while (st.size() > 0) {
            rv.add(st.pop());
        }

        return rv;
    }

    // ---------- ZIGZAG using Deque ----------

    /**
     * levelOrderTraversalZigZag
     * Time: O(n)
     * Space: O(w)
     */
    public static <T> void levelOrderTraversalZigZag(Node<T> node) {
        if (node == null) return;

        Deque<Node<T>> deque = new ArrayDeque<>();
        deque.add(node);

        int level = 1; // odd → left-to-right, even → right-to-left

        while (!deque.isEmpty()) {

            int size = deque.size();

            for (int i = 0; i < size; i++) {

                if (level % 2 == 1) {             // odd level → remove from front
                    node = deque.removeFirst();
                    System.out.print(node.data + " ");

                    // add children normally (left to right)
                    for (Node<T> child : node.children) {
                        deque.addLast(child);
                    }

                } else {                           // even level → remove from back
                    node = deque.removeLast();
                    System.out.print(node.data + " ");

                    // add children in reverse order (right to left)
                    for (int c = node.children.size() - 1; c >= 0; c--) {
                        deque.addFirst(node.children.get(c));
                    }
                }
            }

            System.out.println(); // line break after each level
            level++;              // go to next level
        }
    }

    // ---------- ZIGZAG using Stacks (alternate) ----------

    /**
     * levelOrderTraversalZigZag1
     * Time: O(n)
     * Space: O(w)
     */
    public static <T> void levelOrderTraversalZigZag1(Node<T> node) {
        if (node == null) return;

        Stack<Node<T>> parent_st = new Stack<>();
        parent_st.push(node);
        int level = 1;

        Stack<Node<T>> child_st = new Stack<>();
        while (parent_st.size() > 0) {

            node = parent_st.pop();
            System.out.print(node.data + " ,");

            if (level % 2 == 1) {
                for (int i = 0; i < node.children.size(); i++) {
                    Node<T> child = node.children.get(i);
                    child_st.push(child);
                }
            } else {
                for (int i = node.children.size() - 1; i >= 0; i--) {
                    Node<T> child = node.children.get(i);
                    child_st.push(child);
                }
            }

            if (parent_st.size() == 0) {
                parent_st = child_st;
                child_st = new Stack<>();
                System.out.println();
                level++;
            }
        }
    }

    // ---------- MIRROR ----------

    /**
     * mirrorTree
     * Time: O(n)
     * Space: O(h)
     * Note: mutates the tree
     */
    public static <T> void mirrorTree(Node<T> node) {
        if (node == null) return;

        for (Node<T> child : node.children) {
            mirrorTree(child);
        }

        Collections.reverse(node.children);
    }

    // ---------- REMOVE LEAVES ----------

    /**
     * removeLeaves
     * Time: O(n)
     * Space: O(h)
     * Note: mutates the tree
     */
    public static <T> void removeLeaves(Node<T> node) {
        if (node == null) return;

        for (int i = node.children.size() - 1; i >= 0; i--) {
            Node<T> child = node.children.get(i);
            if (child.children.size() == 0) {
                node.children.remove(i);
            }
        }
        for (Node<T> child : node.children) {
            removeLeaves(child);
        }
    }

    // ---------- FIND ELEMENT (generic equality using equals) ----------

    /**
     * findElement
     * Time: O(n)
     * Space: O(h)
     */
    public static <T> boolean findElement(Node<T> node, T ele) {
        if (node == null) return false;

        if (node.data != null && node.data.equals(ele)) {
            return true;
        }
        for (Node<T> child : node.children) {
            boolean ans = findElement(child, ele);
            if (ans) return true;
        }
        return false;
    }

    // ---------- NODE TO ROOT PATH (generic) ----------

    /**
     * nodeToRootPath
     * Time: O(n)
     * Space: O(h + p) where p is path length (returned ArrayList)
     */
    public static <T> ArrayList<T> nodeToRootPath(Node<T> node, T ele) {
        ArrayList<T> empty = new ArrayList<>();
        if (node == null) return empty;

        if (node.data != null && node.data.equals(ele)) {
            ArrayList<T> ans = new ArrayList<>();
            ans.add(node.data);
            return ans;
        }

        for (Node<T> child : node.children) {
            ArrayList<T> childArr = nodeToRootPath(child, ele);
            if (childArr.size() > 0) {
                childArr.add(node.data);      // <-- correct: add parent (node) while returning
                return childArr;
            }
        }

        return empty;
    }

    // ---------- LOWEST COMMON ANCESTOR (Integer-specific) ----------

    /**
     * lowestCommonAncestor
     * Time: O(n) (two nodeToRootPath calls)
     * Space: O(h + p1 + p2)
     * Note: Integer-specific
     */
    private static Integer lowestCommonAncestor(Node<Integer> root, int n1, int n2) {
        if (root == null) return null;

        ArrayList<Integer> p1 = nodeToRootPath(root, n1);
        ArrayList<Integer> p2 = nodeToRootPath(root, n2);

        if (p1.size() == 0 || p2.size() == 0) {
            return null;  // not found
        }

        int i = p1.size() - 1;
        int j = p2.size() - 1;

        while (i >= 0 && j >= 0 && p1.get(i).equals(p2.get(j))) {
            i--;
            j--;
        }

        return p1.get(i + 1);
    }

    // ---------- DISTANCE BETWEEN TWO NODES (Integer-specific) ----------

    /**
     * distanceBetweenTwoNodes
     * Time: O(n)
     * Space: O(h + p1 + p2)
     * Note: Integer-specific
     */
    private static Integer distanceBetweenTwoNodes(Node<Integer> root, int n1, int n2) {
        if (root == null) return null;

        ArrayList<Integer> p1 = nodeToRootPath(root, n1);
        ArrayList<Integer> p2 = nodeToRootPath(root, n2);

        if (p1.size() == 0 || p2.size() == 0) {
            return null;  // not found
        }

        int i = p1.size() - 1;
        int j = p2.size() - 1;

        while (i >= 0 && j >= 0 && p1.get(i).equals(p2.get(j))) {
            i--;
            j--;
        }

        i++;
        j++;

        return i + j;
    }

    // ---------- ARE TREES SIMILAR (shape only) ----------

    /**
     * areTreeSimilar
     * Time: O(min(n1, n2)) visiting corresponding nodes until mismatch or finish
     * Space: O(h) recursion stack where h is height of the tree being recursed
     * <p>
     * Accepts Node<?> so it can compare structural similarity of two trees whose data types differ.
     */
    public static boolean areTreeSimilar(Node<?> r1, Node<?> r2) {
        if (r1 == null && r2 == null) return true;
        if (r1 == null || r2 == null) return false;

        if (r1.children.size() != r2.children.size()) {
            return false;
        }

        for (int i = 0; i < r1.children.size(); i++) {
            Node<?> child1 = r1.children.get(i);
            Node<?> child2 = r2.children.get(i);
            if (!areTreeSimilar(child1, child2)) {
                return false;
            }
        }

        return true;
    }

    public static boolean areTreeMirror(Node<?> r1, Node<?> r2) {
        if (r1.children.size() != r2.children.size()) {
            return false;
        }

        for (int i = 0; i < r1.children.size(); i++) {
            Node c1 = (Node) r1.children.get(i);
            Node c2 = (Node) r2.children.get(r2.children.size() - i - 1);
            if (!areTreeMirror(c1, c2)) return false;


        }
        return true;
    }

    public static boolean isTreeSymetric(Node root) {
        return areTreeMirror(root, root);
    }

    public static void preOrderTraversal(Node<?> root, ArrayList<Integer> preOrderArr) {

        if (root != null) {
            preOrderArr.add((Integer) root.data);
        }

        for (Node child : root.children) {
            preOrderTraversal(child, preOrderArr);
        }
    }

    public static <T> ArrayList<T> preOrderTraversal(Node<T> root) {

        ArrayList<T> result = new ArrayList<>();

        if (root == null) return result;

        // 1. Add root
        result.add(root.data);

        // 2. Add subtree results from every child
        for (Node<T> child : root.children) {
            result.addAll(preOrderTraversal(child));   // recursive
        }

        return result;
    }

// ---------- PAIR CLASS FOR PREDECESSOR AND SUCCESSOR ----------

    /**
     * Pair class stores predecessor, successor and state for traversal.
     * T is generic → works for Integer, String, or any object type.
     */
    static class Pair<T> {
        T predecessor;
        T successor;
        int state; // 0 → looking for target, 1 → target found, 2 → successor found
        int maxSum = Integer.MIN_VALUE;
        int maxSumNode = -1;
    }


// ---------- METHOD 1: SINGLE TRAVERSAL USING STATE IN OBJECT ----------

    /**
     * Finds predecessor and successor of a given node in a generic tree
     * using a single traversal without extra space.
     * <p>
     * Concept:
     * - Keeps track of traversal "state" in a mutable object (Pair.state).
     * - Primitive ints would not propagate updates across recursive calls.
     * - Using Pair ensures all recursive calls share the same state reference.
     * <p>
     * States:
     * 0 → Looking for the target node
     * 1 → Target node found, next node visited will be successor
     * 2 → Successor found, traversal can continue but no further updates
     *
     * @param root The current node in traversal
     * @param data The value whose predecessor and successor are needed
     * @param ans  The Pair object holding predecessor, successor, and state
     *             <p>
     *             Time Complexity: O(n) → Visits each node once
     *             Space Complexity: O(h) → Recursion stack, h = height of tree
     */
    public static <T> void predecessorAndSuccessor(Node<T> root, T data, Pair<T> ans) {

        if (ans.state == 0) { // target not found yet
            if (root.data.equals(data)) {
                ans.state = 1; // found target → next node will be successor
            } else {
                ans.predecessor = root.data; // last visited node becomes predecessor
            }
        } else if (ans.state == 1) { // target found, now successor
            ans.successor = root.data;
            ans.state = 2; // successor found → done
        }

        // Recurse for all children
        for (Node<T> child : root.children) {
            predecessorAndSuccessor(child, data, ans);
        }
    }


// ---------- METHOD 2: USING PREORDER ARRAY ----------

    /**
     * Finds predecessor and successor by first collecting the preorder traversal
     * of the tree in a list and then scanning the list.
     * <p>
     * Concept:
     * - Build a linear representation of the tree (preorder array).
     * - Predecessor = element before the target in the array.
     * - Successor = element after the target in the array.
     * - Simpler to reason about, but uses extra space for traversal list.
     *
     * @param root The root of the tree
     * @param data The value to find predecessor and successor for
     * @param ans  Pair object to store predecessor and successor
     *             <p>
     *             Time Complexity: O(n) → Traversals to create preorder array + O(n) scan = O(n)
     *             Space Complexity: O(n) → Preorder list + recursion stack O(h)
     */
    public static <T> void predecessorAndSuccessor1(Node<T> root, T data, Pair<T> ans) {

        ArrayList<T> prearr = preOrderTraversal(root); // collect preorder

        for (int i = 0; i < prearr.size(); i++) {
            if (prearr.get(i).equals(data)) {

                // predecessor
                if (i - 1 >= 0) ans.predecessor = prearr.get(i - 1);

                // successor
                if (i + 1 < prearr.size()) ans.successor = prearr.get(i + 1);

                return; // found → stop
            }
        }
    }

    static int ceil = Integer.MAX_VALUE;   // smallest number > data // smallest among largest values
    static int floor = Integer.MIN_VALUE;  // largest number < data // largest among smaller values

    public static void ceilAndFloor(Node<Integer> root, int data) {

        if (root.data > data) {
            // candidate for ceil
            ceil = Math.min(ceil, root.data);
        } else if (root.data < data) {
            // candidate for floor
            floor = Math.max(floor, root.data);
        }

        for (Node child : root.children) {
            ceilAndFloor(child, data);
        }

    }

    public static Integer kthSmallestElement(Node root, int k) {

        ceil = Integer.MAX_VALUE;
        int factor = Integer.MIN_VALUE;

        for (int i = 0; i < k; i++) {
            ceilAndFloor(root, factor);
            factor = ceil;
            ceil = Integer.MAX_VALUE;
        }

        return factor;
    }


    public static Integer kthLargestElement(Node root, int k) {

        floor = Integer.MIN_VALUE;
        int factor = Integer.MAX_VALUE;

        for (int i = 0; i < k; i++) {
            ceilAndFloor(root, factor);
            factor = floor;
            floor = Integer.MIN_VALUE;
        }

        return factor;
    }


// VERSION 1: Collect + Sort
// -----------------------------
// Time Complexity:  O(n log n)
// Space Complexity: O(n)
// Explanation: Traverse entire tree, collect all values into a list,
// sort it, and pick the k-th largest.

    public static Integer kthLargest_CollectAndSort(Node<Integer> root, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        preOrderTraversal(root, list);
        Collections.sort(list); // ascending

        // k-th largest means: element at (size - k)
        return list.get(list.size() - k);
    }


    // -----------------------------
// VERSION 3: Min-Heap of size k (Best Industry Practice)
// -----------------------------
// Time Complexity:  O(n log k)
// Space Complexity: O(k)
// Explanation:
// Maintain a min-heap of size k.
// Heap stores the k largest values so far.
// If heap grows > k, remove smallest.
// At end, heap.peek() is the k-th largest.

    public static Integer kthLargest_Heap(Node<Integer> root, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);
        HeplerF(root, minHeap, k);

        return minHeap.peek();
    }

    private static void HeplerF(Node<Integer> node,
                                PriorityQueue<Integer> heap,
                                int k) {

        if (node == null) return;

        // Add to heap
        heap.offer(node.data);

        // If heap grows larger than k, remove smallest
        if (heap.size() > k) {
            heap.poll();
        }

        for (Node<Integer> child : node.children) {
            HeplerF(child, heap, k);
        }
    }

    //Node with maximum sum of subtree
    public static int maxSumNodeAndMaxSumSubtree(Node<Integer> root, Pair ans) {

        int sum = root.data;

        for (Node<Integer> child : root.children) {
            sum += maxSumNodeAndMaxSumSubtree(child, ans);
        }

        if (sum > ans.maxSum) {
            ans.maxSum = sum;
            ans.maxSumNode = root.data;
        }

        return sum;
    }


    // ---------- MAIN ----------
    public static void main(String[] args) {

        Integer[] arr = {10, 20, 50, null, 60, null, null, 30, 70, null, 80, 110, null, 120, null, null, 90, null, null, 40, 100, null, null, null};
        Integer[] mirroredArr = {
                10,
                40, 100, null, null,
                30, 90, null, 80, 120, null, 110, null, null, 70, null, null,
                20, 60, null, 50, null, null,
                null
        };
        Integer[] symmetricArr = {
                1,
                2, 4, null, 5, null, null,
                3, null,
                2, 5, null, 4, null, null,
                null
        };

        String[] similar = {
                "A", "B", "E", null, "F", null, null,
                "C", "G", null, "H", "J", null, "K", null, null, "I", null, null,
                "D", "L", null, null, null
        };
        String[] notSimilar = {
                "A", "B", "E", null, "F", null, null,
                "C", "G", null, "H", "J", null, "K", null, null, "I", "M", null, null, // added extra child "M" under "I"
                "D", "L", null, null, null
        };


        // construct integer tree and string tree
        Node<Integer> root1 = constructGenericTree(arr);
        Node<Integer> mirrorTreeRoot = constructGenericTree(mirroredArr);
        Node<String> root2 = constructGenericTree(similar);
        Node<String> root3 = constructGenericTree(notSimilar);

        // tests (uncomment to run any)
//        displayGenricTree(root1);
//        System.out.println("Size: " + genericTreeSize(root1));
//        genericTreeSize1(root1);
//        System.out.println("Size1: " + size);
//        System.out.println("MaxNode: " + genericTreeMaxNode(root1));
//        System.out.println("Height (edges): " + genericTreeHeight(root1));
//        traversalPrint(root1);
//
//        System.out.println("--- Level Order ---");
//        levelOrderTraversal(root1);
//
//        System.out.println("--- Level Order LineWise ---");
//        levelOrderTraversalLineWise(root1);
//
//        System.out.println("--- Level Order LineWise2 ---");
//        levelOrderTraversalLineWise2(root1);
//
//        System.out.println("--- ZigZag (Deque) ---");
//        levelOrderTraversalZigZag(root1);
//
//        System.out.println("--- ZigZag (Stacks) ---");
//        levelOrderTraversalZigZag1(root1);
//
//        // reverseQueue example
//        Queue<Node<Integer>> q = new ArrayDeque<>();
//        q.add(root1.children.get(0)); // just demo element
//        Queue<Node<Integer>> rq = reverseQueue(q);
//        System.out.println("Reversed queue head: " + (rq.peek() != null ? rq.peek().data : "null"));
//
//        System.out.println("Find 110: " + findElement(root1, 110));
//        System.out.println("Node->Root path for 110: " + nodeToRootPath(root1, 110));
//        System.out.println("LCA(110, 120): " + lowestCommonAncestor(root1, 110, 120));
//        System.out.println("Distance(110, 120): " + distanceBetweenTwoNodes(root1, 110, 120));

//        // areTreeSimilar (structural comparison only; types can differ)
//        System.out.println("areTreeSimilar(root1, root2) TRUE = " + areTreeSimilar(root1, root2));
//        System.out.println("areTreeSimilar(root1, root2) FALSE = " + areTreeSimilar(root3, root2));

//        System.out.println(areTreeMirror(root1, root3));

//        ArrayList<Integer> preOrderArr = new ArrayList<>();
//        ArrayList<Integer> preOrderArr1 = new ArrayList<>();
//        preOrderTraversal1(root1, preOrderArr);
//        System.out.println(preOrderArr);
//        preOrderTraversal1(root1, preOrderArr1);
//        System.out.println(preOrderArr1);

//        Pair ans = new Pair<>();
//        Pair ans1 = new Pair<>();
//        predecessorAndSuccessor1(root1, 110, ans);
//        predecessorAndSuccessor(root1, 110,ans1);
//        System.out.println(ans.predecessor + " " + ans.successor);
//        System.out.println(ans1.predecessor + " " + ans1.successor);

//        ceilAndFloor(root1, 105);
//        System.out.println("ceil:" + ceil +  " floor:" + floor);

//        System.out.println(kthLargestElement(root1, 2));
//        System.out.println(kthSmallestElement(root1, 2));

//        Pair p = new Pair();
//        maxSumNodeAndMaxSumSubtree(root1,p);
//        System.out.println("max sum:" + p.maxSum + " max sum node:" + p.maxSumNode);


    }

}
