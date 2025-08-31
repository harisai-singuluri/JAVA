import java.util.Scanner;

public class calculator {
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        // char operator = sc.next(); == sc.next() returns a String, not a char
        // Convert the first character of the string to char 
        char operator = sc.next().charAt(0); // as we need to store a single character we wrote like this.
        switch (operator){
            case '+':
                System.out.println(a + b);
                break;
            case '-':
                System.out.println(a - b);
                break;
            case '*':
                System.out.println(a * b);
                break;
            case '/':
                if (b != 0) {
                    System.out.println(a / b); }
                break;
            default:
                System.out.println("Invalid operator");
        }
}
}
