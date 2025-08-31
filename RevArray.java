import java.util.Arrays; 

public class RevArray {
public static void ReverseArray(int numbers[]){
        int start = 0; int end = numbers.length-1;
        while(start<end){
            int temp = numbers[start];
            numbers[start] = numbers[end];
            numbers[end] = temp;
            start++;
            end--;
    }
}
    public static void main(String[] args){
        int[] arr = {1,2,3,4};
        ReverseArray(arr);
        for(int i = 0;i<arr.length;i++){
        System.out.print(Arrays.toString(arr));}
    }
}
