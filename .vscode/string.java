import java.util.*;

class StringVowelCheck {
    public static void main(String[] args) {
        String str = "I AM HARISAI";

        str = str.toLowerCase();

        System.out.println("Vowels in the string:");
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println(ch + " at index " + i);
            }
        }
    }
}
