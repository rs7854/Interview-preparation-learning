package GFG160.Arrays;

public class SecondLargest {

    static Integer secondLargest(int[] arr){
        if (arr == null || arr.length < 2) return null;

        Integer largest = null;
        Integer second  = null;

        for(int num :arr){
            if(largest == null || num > largest){
                second = largest;
                largest = num;
            }else if(num!=largest && (second==null || num>second)){
                second = num;
            }
        }
        return second;
    }

    public static void main(String[] args) {
        int[] arr = {10,5,10,11,7,9};
        System.out.println("ans:" + secondLargest(arr));
    }
}
