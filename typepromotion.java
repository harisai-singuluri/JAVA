public class typepromotion {
    public static void main(String[] args){
        byte a = 25;
        int b = 10;
        char c = 'A'; // ASCII value of 'A' is 65 JAVA STORES CHAR AS INT IN MEMORY
        float d = 5.5f;
        double e = 2.5;
 
//here when you use int instead of double of it will give error because the result of the
// operation is stored in larger data tyepe among them used.
        // Type promotion in arithmetic operations
        // The result of the operation is promoted to the largest data type involved
        System.out.println( a + b + c + d + e); // output is a double value because of that among all types double is the largest.
}
}
