public class character {
    public static void main(String[] args){
        
        // In Java, character is stored as a number internally.
        // That number is assigned according to the ASCII table.
        // Example: 'A' = 65, 'a' = 97

        // Declaring characters
        char ch = 'A';   // Capital A
        char ch1 = 'B';  // Capital B
        char ch2 = 'a';  // Small a
        char ch3 = '0';  // Digit 0
        char ch4 = '1';  // Digit 1

        // Converting characters into their ASCII numbers using type casting
        int H = (int)ch;   // 'A' becomes 65
        int H1 = (int)ch1; // 'B' becomes 66
        int H2 = (int)ch2; // 'a' becomes 97
        int H3 = (int)ch3; // '0' becomes 48
        int H4 = (int)ch4; // '1' becomes 49

        // Printing all the ASCII values
        System.out.println(H+" "+H1+" "+H2+" "+H3+" "+H4);
    }
}

