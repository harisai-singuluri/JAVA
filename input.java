// Import everything from java.util package
import java.util.*;

public class input {
    public static void main(String[] args) {
        
        // Create a Scanner object for taking input from the user
        Scanner sc = new Scanner(System.in);
// following all which are in the format sc.xxxx() are sued to based on the type of input 
        // --- Input for int ---
        System.out.print("Enter an integer (int): ");
        int intVal = sc.nextInt();

        // --- Input for float ---
        System.out.print("Enter a float: ");
        float floatVal = sc.nextFloat();

        // --- Input for double ---
        System.out.print("Enter a double: ");
        double doubleVal = sc.nextDouble();

        // --- Input for long ---
        System.out.print("Enter a long: ");
        long longVal = sc.nextLong();

        // --- Input for short ---
        System.out.print("Enter a short: ");
        short shortVal = sc.nextShort();

        // --- Input for byte ---
        System.out.print("Enter a byte: ");
        byte byteVal = sc.nextByte();

        // --- Input for boolean ---
        System.out.print("Enter a boolean (true/false): ");
        boolean boolVal = sc.nextBoolean();

        // After using nextInt(), nextFloat(), etc., consume the leftover newline
        sc.nextLine();

        // --- Input for single word (String) ---
        System.out.print("Enter a single word: ");
        String word = sc.next();

        sc.nextLine(); // consume leftover newline

        // --- Input for full line (String) ---
        System.out.print("Enter a full line: ");
        String fullLine = sc.nextLine();

        // --- Input for single character ---
        System.out.print("Enter a single character: ");
        char ch = sc.next().charAt(0); // read string and take first character

        // Printing all the collected inputs
        System.out.println("\n--- Your Inputs ---");
        System.out.println("Integer: " + intVal);
        System.out.println("Float: " + floatVal);
        System.out.println("Double: " + doubleVal);
        System.out.println("Long: " + longVal);
        System.out.println("Short: " + shortVal);
        System.out.println("Byte: " + byteVal);
        System.out.println("Boolean: " + boolVal);
        System.out.println("Word: " + word);
        System.out.println("Full Line: " + fullLine);
        System.out.println("Character: " + ch);

        // Close the Scanner
        sc.close();
    }
}
