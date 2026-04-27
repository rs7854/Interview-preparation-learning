package DSALearning.BinaryTrees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class PractiseBT {

    static List<Integer> order ;
    public static void practise(Node<Integer> root){

        Queue<Node<Integer>> queue = new ArrayDeque<>();
        queue.add(root);

        while(!queue.isEmpty()){
            int size = queue.size();

            for(int i=0;i<size;i++){
                Node<Integer> node = queue.remove();
                System.out.print(node.data+" ,");

                if(node.left!=null) queue.add(node.left);
                if(node.right!=null) queue.add(node.right);
            }

            System.out.println();
        }


    }

    public static void main(String[] args) {

        Integer[] arr = {
                50, 25, 12, null, null, 37, 30, null, null, null,
                75, 62, null, 70, null, null, 87, null, null
        };

        ConstructBT<Integer> constructBT = new ConstructBT<>();
        Node<Integer> root = constructBT.constructBT(arr);

        order = new ArrayList<>();
        practise(root);
        System.out.println(order);

    }
}
