public class removedups {

        // ✅ This is the main method to start the program
        public static void main(String[] args) {
            String input = "aabbccde";  // Input string
            String result = removeDuplicates(input);  // Call our function
            System.out.println("Output: " + result);  // Print final result
        }
    
        // ✅ This method is the entry point to start recursion
        public static String removeDuplicates(String str) {
            // We start from index 0, and create a boolean array of 26 letters (a to z)
            return helper(str, 0, new boolean[26]);
        }
    
        // ✅ This is the recursive method that removes duplicates
        private static String helper(String str, int idx, boolean[] map) {
            // 🛑 Base Case: If we've checked all characters, return empty string
            if (idx == str.length()) {
                return "";
            }
    
            // Get the current character at position idx
            char currChar = str.charAt(idx);
    
            // Check if the character has already appeared
            if (map[currChar - 'a']) {
                // ✅ If yes, skip this character and move to the next one
                return helper(str, idx + 1, map);
            } else {
                // ✅ If no, mark this character as seen
                map[currChar - 'a'] = true;
    
                // Add this character to the result, and process the rest of the string
                return currChar + helper(str, idx + 1, map);
            }
        }
    }
    
