import java.util.Scanner;

public class incometax{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();
        int tax;
        if(income <= 1200000){
            tax = 0;
        }
        else if(income > 1200000 && income <= 200000){
            tax = (int)(income * 0.1);
        }  
        else {
            tax = (int)(income * 0.3);
        }
        System.out.println("tax is" + tax);


    }
}