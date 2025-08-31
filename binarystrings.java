public class binarystrings { 
            public static void main(String[] args) {
            int n = 3;
            printBinaryStrings(n, "", 0);
        }
    // to print binary strings without cinsecutive ones
        public static void printBinaryStrings(int n, String str, int lastDigit) {
            // ✅ BASE CASE: Only here we print!
            if (str.length() == n) {
                System.out.println(str);   // 💥 Print happens ONLY here
                return;
            }
    
            // ✅ Always add '0'
            printBinaryStrings(n, str + "0", 0);
    
            // ✅ Add '1' only if last digit was '0'
            if (lastDigit == 0) {
                printBinaryStrings(n, str + "1", 1);
            }
        }
    }

