public class friendspairing {

        // Main method to run the code
        public static void main(String[] args) {
            int n = 4;  // Total number of friends
            int totalWays = countWays(n);
            System.out.println("Total ways to pair " + n + " friends: " + totalWays);
        }
    
        // Recursive function to count pairing ways
        public static int countWays(int n) {
            // ✅ Base Case 1: If no friends or 1 friend, only 1 way (stay single)
            if (n == 0 || n == 1) {
                return 1;
            }
    
            // ✅ Base Case 2: If 2 friends, they can:
            // (1) both stay single → (1)(2)
            // (2) or pair up → (1,2)
            if (n == 2) {
                return 2;
            }
    
            // 🔁 Recurrence:
            // Friend 'n' can:
            // 1️⃣ Stay single → solve for (n-1) friends
            int singleWays = countWays(n - 1);
    
            // 2️⃣ Pair up with any of the (n - 1) others
            // For each pair, solve for remaining (n - 2) friends
            int pairWays = (n - 1) * countWays(n - 2);
    
            // 🧮 Total ways = singleWays + pairWays
            return singleWays + pairWays;
        }
    }
    
