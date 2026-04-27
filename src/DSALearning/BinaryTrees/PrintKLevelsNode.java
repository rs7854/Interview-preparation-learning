package DSALearning.BinaryTrees;

import java.util.ArrayDeque;
import java.util.Queue;

public class PrintKLevelsNode<T> {


    static <T> void printKLevelNodes(Node<T> node, int k) {
        Queue<Node<T>> queue = new ArrayDeque<>();
        queue.add(node);

        int i = 0;
        while (i < k) {

            int size = queue.size();
            while(size > 0) {
                Node<T> first = queue.remove();
                if (first.left != null) {
                    queue.add(first.left);
                }
                if (first.right != null) {
                    queue.add(first.right);
                }
                size--;
            }

            i++;
        }

        for (Node<T> n : queue) {
            System.out.print(n.data + ",");
        }
    }

    static <T> void printKLevelNodes1(Node<T> node, int k) {
        if (node == null) return;
        if (k == 0) {
            System.out.print(node.data + ",");
            return;
        }

        printKLevelNodes1(node.left, k - 1);
        printKLevelNodes1(node.right, k - 1);
    }



    public static void main(String[] args) {

        Integer[] arr = {
                50, 25, 12, null, null, 37, 30, null, null, null,
                75, 62, null, 70, null, null, 87, null, null
        };

        ConstructBT<Integer> constructBT = new ConstructBT<>();
        Node<Integer> root = constructBT.constructBT(arr);

        printKLevelNodes(root, 3);

    }
}
