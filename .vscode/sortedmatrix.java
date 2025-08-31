import java.util.*;
public class sortedmatrix {
    public static void Sortedmatrix(int[][] matrix,int target){
        int m = matrix.length;
        int n = matrix[0].length;
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if(matrix[i][j] == target){
                    System.out.print("target found at " +  matrix[i][j] );
                    return;
                    //exist whole method immediately if and ony if target found.
                }
            }
        }
            System.out.print("not found");
        }
    public static void main(String[] args){
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int target = 8;
        Sortedmatrix(matrix,target);
    }
}
