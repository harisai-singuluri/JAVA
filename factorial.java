import java.util.*;
public class factorial {
    public static void maim(String[] args){
        int factorial = 1;
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for(int i = 0;i<=num;i++){
            factorial *= (i); // Calculate factorial
        }
        System.out.println("Factorial of " + num + " is: " + factorial); // Print the factorial
    }
}
