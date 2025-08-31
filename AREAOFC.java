import java.util.Scanner;

public class AREAOFC {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the circle:");
        int radius = sc.nextInt();
        double area = Math.PI * radius * radius; // area of circle
        System.out.println(area);

    }
    
    
}
