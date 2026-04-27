package DSALearning.BinaryTrees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class RecursiveTraversals {

    // PREORDER: Root → Left → Right
    public static <T> void preOrderTraversal(Node<T> node, ArrayList<T> pre) {
        if (node == null) return;

        pre.add(node.data);
        preOrderTraversal(node.left, pre);
        preOrderTraversal(node.right, pre);
    }

    // INORDER: Left → Root → Right
    public static <T> void inOrderTraversal(Node<T> node, ArrayList<T> in) {
        if (node == null) return;

        inOrderTraversal(node.left, in);
        in.add(node.data);
        inOrderTraversal(node.right, in);
    }

    // POSTORDER: Left → Right → Root
    public static <T> void postOrderTraversal(Node<T> node, ArrayList<T> post) {
        if (node == null) return;

        postOrderTraversal(node.left, post);
        postOrderTraversal(node.right, post);
        post.add(node.data);
    }

    public static <T> void LevelOrderTraversal(Node<T> node){
        if(node==null) return;

        Queue<Node<T>> queue = new ArrayDeque<>();
        queue.add(node);

        while (!queue.isEmpty()){
                int size = queue.size();

                for(int i = 0; i < size; i++){
                    Node<T> node1 = queue.remove();
                    System.out.print(node1.data + " ");

                    if(node1.left!=null){
                        queue.add(node1.left);
                    }

                    if(node1.right!=null){
                        queue.add(node1.right);
                    }

                }
            System.out.println();
        }

    }

    public static class Pair<T> {
        Node<T> node;
        int level;

        Pair(Node<T> node, int level) {
            this.node = node;
            this.level = level;
        }
    }

    public static <T> void levelOrderTraversal(Node<T> node, ArrayList<Pair<T>> levelOrder) {

        if (node == null) return;

        Queue<Pair<T>> queue = new ArrayDeque<>();
        queue.add(new Pair<>(node, 0));

        while (!queue.isEmpty()) {

            Pair<T> p = queue.remove();
            levelOrder.add(p);

            Node<T> current = p.node;

            if (current.left != null)
                queue.add(new Pair<>(current.left, p.level + 1));

            if (current.right != null)
                queue.add(new Pair<>(current.right, p.level + 1));
        }
    }


    public static <T> void printOrderTraversal(ArrayList<T> arr) {
        for (T val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    public static <T> void printLevelOrderTraversal(ArrayList<Pair<T>> list) {

        int currentLevel = 0;

        for (Pair<T> p : list) {

            if (p.level != currentLevel) {
                System.out.println();       // new line for next state
                currentLevel = p.level;
            }

            System.out.print(p.node.data + " ");
        }
    }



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
        ArrayList<Pair<Integer>> levelOrder = new ArrayList<>();


        preOrderTraversal(root, preOrder);
        inOrderTraversal(root, inOrder);
        postOrderTraversal(root, postOrder);
        levelOrderTraversal(root, levelOrder);

        System.out.print("PreOrder: ");
        printOrderTraversal(preOrder);

        System.out.print("InOrder: ");
        printOrderTraversal(inOrder);

        System.out.print("PostOrder: ");
        printOrderTraversal(postOrder);

        System.out.println("LevelOrder: ");
        LevelOrderTraversal(root);
//        printLevelOrderTraversal(levelOrder);
    }
}
