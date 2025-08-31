import java.util.*;

public class spiralmatrix {
    public static void Spiralmatrix(int[][] matrix){
        int sr = 0;
        int er = matrix.length - 1;
        int sc = 0;
        int ec = matrix[0].length - 1;

        while(sr <= er && sc <= ec){

            //top-left to right
            if (sr <= er) {
                for(int i = sc; i <= ec; i++){
                    System.out.print(matrix[sr][i] + " ");
                }
            }

            //right-top to bottom
            if (sc <= ec) {
                for(int j = sr + 1; j <= er; j++){
                    System.out.print(matrix[j][ec] + " ");
                }
            }

            //bottom -right to left;
            if(sr < er){ // to avoid printing same row twice
                for(int i = ec - 1; i >= sc; i--){
                    System.out.print(matrix[er][i] + " ");
                }
            }

            //left - bottom to top;
            if(sc < ec){ // to avoid printing same col twice
                for(int j = er - 1; j > sr; j--){
                    System.out.print(matrix[j][sc] + " ");
                }
            }

            sr++;   // 🔁 Go to next row from top (we already printed current top row)
            er--;   // 🔁 Come one row up from bottom (bottom row is already printed)
            sc++;   // 🔁 Go to next column from left (left column is done)
            ec--;   // 🔁 Come one column back from right (right column is done)
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1,  2,  3},
            {4,  5,  6},
            {7,  8,  9}
        };
        Spiralmatrix(matrix);  
    }
}
