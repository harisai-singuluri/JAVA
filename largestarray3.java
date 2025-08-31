import java.util.*;
public class largestarray3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
         // Prompt user for input
        int n = sc.nextInt(); // Read the size of the array
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt(); // Read each element of the array   
        }     
            int first = Integer.MIN_VALUE;
            int second = Integer.MIN_VALUE;
            int third = Integer.MIN_VALUE;
            for(int num : arr){ // enhanced for loop
                if(num > first){
                    third = second;
                    second = first;
                    first = num;
                }
                else if(num > second && num != first){
                    third = second;
                    second = num;
                }
                else if(num>third && num != second && num != first){
                    third = num;
                }
                
                }
                if(third == Integer.MIN_VALUE){ //
                    System.out.println("No unique elements in the array or all the elements are duplicate in the array.");
                } else {
                    System.out.println("The third largest element is: " + third); // Print the third largest element
                }
                sc.close(); // Close the scanner to prevent resource leaks  

            }

}
