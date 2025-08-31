import java.util.*;
public class positive {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        String Str = (a>=0) ? "positive" : "negative";
        System.out.println(Str);
    }
    
}
