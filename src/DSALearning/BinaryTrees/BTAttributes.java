package DSALearning.BinaryTrees;

public class BTAttributes<T extends Comparable<T>> {

    // ------------------------ SIZE ------------------------
    public Integer size(Node<T> root){
        if(root == null){
            return 0;
        }
        int ls = size(root.left);
        int rs = size(root.right);
        return ls + rs + 1;
    }

    // ------------------------ HEIGHT ------------------------
    public Integer height(Node<T> root){
        if(root == null){
            return 0;  // height of empty tree = 0
        }
        int lh = height(root.left);
        int rh = height(root.right);
        return Math.max(lh, rh) + 1;
    }

    // ------------------------ SUM ------------------------
    // Only valid when T is Number (Integer, Double, Float, Long)
    public Integer sum(Node<T> root){
        if(root == null){
            return 0;
        }
        int ls = sum(root.left);
        int rs = sum(root.right);
        return ls + rs + ((Number) root.data).intValue();
    }

    // ------------------------ MAXIMUM NODE ------------------------
    public Node<T> maximumNode(Node<T> root){
        if(root == null){
            return null;
        }

        Node<T> maxNode = root;

        Node<T> leftMax = maximumNode(root.left);
        Node<T> rightMax = maximumNode(root.right);

        if(leftMax != null && leftMax.data.compareTo(maxNode.data) > 0){
            maxNode = leftMax;
        }

        if(rightMax != null && rightMax.data.compareTo(maxNode.data) > 0){
            maxNode = rightMax;
        }

        return maxNode;
    }

    public static void main(String[] args) {

        Integer[] arr = {50, 25, 12, null, null, 37, 30, null, null, null, 75, 62, null, 70, null, null, 87, null, null};
        ConstructBT<Integer> constructBT = new ConstructBT<>();
        Node<Integer> root = constructBT.constructBT(arr);

        BTAttributes<Integer> btAttributes = new BTAttributes<>();
        System.out.println("Size:" + btAttributes.size(root));
        System.out.println("Height:" + btAttributes.height(root));
        System.out.println("Sum:" + btAttributes.sum(root));
        System.out.println("MaximumNode:" + btAttributes.maximumNode(root).data);


    }
}
