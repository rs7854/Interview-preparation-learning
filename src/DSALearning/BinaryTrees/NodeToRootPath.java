package DSALearning.BinaryTrees;

import java.util.ArrayList;
import java.util.List;

public class NodeToRootPath<T> {



    public static <T> List<T> nodeToRootPath(Node<T> root, T node) {
        List<T> ans = new ArrayList<>();
        if (root == null) return ans;

        if (root.data.equals(node)) {
            ans.add(root.data);
            return ans;
        }

        List<T> left = nodeToRootPath(root.left, node);
        if (!left.isEmpty()) {
            left.add(root.data);
            return left;
        }

        List<T> right = nodeToRootPath(root.right, node);
        if (!right.isEmpty()) {
            right.add(root.data);
            return right;
        }

        return ans;
    }



    public static void main(String[] args) {

        Integer[] arr = {
                50, 25, 12, null, null, 37, 30, null, null, null,
                75, 62, null, 70, null, null, 87, null, null
        };

        ConstructBT<Integer> constructBT = new ConstructBT<>();
        Node<Integer> root = constructBT.constructBT(arr);

        System.out.println(nodeToRootPath(root, 70));

    }
}
