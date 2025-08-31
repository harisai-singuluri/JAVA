public class typepromotion1 {
    public static void main(String[] args) {
        byte b = 10;
        // byte a = b*2; // This will cause a compilation error
        // because b*2 is promoted to int
        // and cannot be assigned to byte without explicit casting
        byte a = (byte) (b * 2); // Explicit casting to byte
        System.out.println(a); // Output: 20
    }
    
}
