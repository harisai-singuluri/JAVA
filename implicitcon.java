public class implicitcon {
    public static void main(String[] args) {
        // Implicit type conversion happens when a smaller data type is converted to a larger data type
        int intVal = 10;
        double doubleVal = intVal; // int to double conversion
        System.out.println("Implicit conversion from int to double: " + doubleVal);

        // Implicit type conversion in arithmetic operations
        float floatVal = 5.5f;
        double result = intVal + floatVal; // int and float to double
        System.out.println("Result of int + float (implicit conversion): " + result);
    }
    
}
