import java.util.*;
public class twodarray {
    public static void TWODARRAY(){
        Scanner sc = new Scanner(System.in);

        // Input with prompts
        System.out.print("Enter number of rows: ");
        int m = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int n = sc.nextInt();

        int[][] arr = new int[m][n];

        // Read elements
        System.out.println("Enter " + (m * n) + " elements:");
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        // Print 2D array nicely
        System.out.println("Your 2D Array is:");
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println(); // new row
        }
    }

    public static void main(String[] args){
        TWODARRAY();
    }
}
