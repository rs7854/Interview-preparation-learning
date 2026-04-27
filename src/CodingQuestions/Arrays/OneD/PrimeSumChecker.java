package CodingQuestions.Arrays.OneD;

public class PrimeSumChecker {

    public static boolean isPrime(int num) {

        if (num == 2) return true;
        if (num <= 1 || num % 2 == 0) return false;

        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static void checkPrimeSum(int n) {
        boolean found = false;

        for (int i = 2; i <= n / 2; i++) {
            int complement = n - i;
            if (isPrime(i) && isPrime(complement)) {
                System.out.println(n + " = " + i + " + " + complement);
                found = true;
            }
        }

        if (!found) {
            System.out.println(n + " cannot be expressed as the sum of two prime numbers.");
        }
    }

    public static void main(String[] args) {

        checkPrimeSum(34);
    }
}
