package DSALearning.BinaryTrees;

import java.util.ArrayList;
import java.util.List;

public class KLevelsSoFar<T> {


    public static <T> List<Node<T>> nodeToRootPath(Node<T> root, T data) {

        List<Node<T>> ans = new ArrayList<>();
        if (root == null) return ans;

        if (data.equals(root.data)) {
            ans.add(root);
            return ans;
        }

        List<Node<T>> lans = nodeToRootPath(root.left, data);
        if (!lans.isEmpty()) {
            lans.add(root);
            return lans;
        }

        List<Node<T>> rans = nodeToRootPath(root.right, data);
        if (!rans.isEmpty()) {
            rans.add(root);
            return rans;
        }

        return ans;
    }

    static <T> void klevelsDown(Node<T> root, int k, Node blocker) {

        if (root == null || k < 0 || root == blocker) {
            return;
        }

        if (k == 0) {
            System.out.print(root.data + " ,");
            return;
        }


        klevelsDown(root.left, k - 1, blocker);
        klevelsDown(root.right, k - 1, blocker);
    }

    public static void kLevelsSoFar(Node<Integer> root, Integer data, int k) {
        List<Node<Integer>> nTRP = nodeToRootPath((Node<Integer>) root, data);
        for (int i = 0; i < nTRP.size(); i++) {
            klevelsDown(nTRP.get(i), k - i, i == 0 ? null : nTRP.get(i - 1));
        }


    }


    public static void main(String[] args) {

        Integer[] arr = {
                10, 20, 30, 40, 50, null, null, 60, null, null, 70, 1,
                null, null, 2, null, null, 80, 4, null, null, 8, null, null, null
        };

        ConstructBT<Integer> constructBT = new ConstructBT<>();
        Node<Integer> root = constructBT.constructBT(arr);

        kLevelsSoFar(root, 40, 3);


    }
}
