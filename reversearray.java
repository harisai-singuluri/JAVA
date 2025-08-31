import java.util.*;
public class reversearray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5}; // Example array
        int n = arr.length;

        int[] revArr = new int[n]; // Create new array of same size

        for (int i = 0; i < n; i++) {
            revArr[i] = arr[n - 1 - i];
        }
        System.out.print("Reversed Array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(revArr[i] + " ");
        }
        System.out.println(Arrays.toString(revArr)); // to print in a array format 

    }
}
