package CodingQuestions.Arrays.OneD;

public class FindFactorial {

    static long findFactorialIterative(int n){
       long fact = 1;
        for(int i=2;i<=n;i++){
            fact*=i;
        }
        return fact;
    }

    static long findFactorialRecursive(int n){
        if(n<=1) return 1;
       return n*findFactorialRecursive(n-1);
    }


    public static void main(String[] args) {

        System.out.println("Iterative factorial: " + findFactorialIterative(5)); // 120
        System.out.println("Recursive factorial: " + findFactorialRecursive(5)); // 120
    }

}
