import java.util.*;

public class pairs {
    public static void pairs(int nums[]) {
        int tp = 0;
        for(int i = 0; i < nums.length; i++) {
            int curr = nums[i];
            for(int j = i + 1; j < nums.length; j++) {
                int sec = nums[j];
                System.out.println("(" + curr + "," + sec + ")");
                tp++;
            }
            
        }
        System.out.println(tp);//total pairs
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5,6};
        pairs(arr); 
    }
}
