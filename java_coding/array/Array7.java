package array;

public class Array7 {
    // Q. Check a number is prime or not
    public static void main(String[] args) {
        int num = 15;

        if (isPrime(num)) {
            System.out.println("Number is prime ");
        } else {
            System.out.println("Number is not prime");
        }
    }

    private static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}
