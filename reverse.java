public class reverse {
    public static void main(String[] args){
        int n = 10899;
        int rev = 0; // Initialize reverse number
        while(n>0){
            int lastdigit = n%10; // Get the last digit
            rev = (rev * 10) + lastdigit; // Update the reverse number
            n = n/10; // Remove the last digit from n
        }
        System.out.println(rev); // Print a new line after printing all digits
    }
}
//reverse = (rev * 10) + lastdigit.




/*public class reverse {
    public static void main(String[] args){
        int n = 10899;
        while(n > 0){
            int lastdigit = n % 10; // Get the last digit
            System.out.print(lastdigit); // Print the last digit
            n = n / 10; // Remove the last digit from n
        }
    }
}
 */