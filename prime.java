import java.util.*;

public class prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Check special cases
        if (n <= 1) {
            System.out.println("NOT PRIME");
            return; // Exit early
        }

        boolean isPrime = true; // Assume n is prime

        // Check for factors from 2 to √n
        // Use Math.sqrt(n) to stop checking once you've crossed the halfway point of factor pairs.
        for (int i = 2; i <= Math.sqrt(n); i++) { // we can use n-1 but its only for small numbers THAT THE MATH.SQRT IS CORRECT FOR GOOD NUMBERS
            if (n % i == 0) {
                isPrime = false; // Found a factor
                break; // No need to continue
            }
        }

        if (isPrime) {
            System.out.println("PRIME");
        } else {
            System.out.println("NOT PRIME");
        }
    }
}
