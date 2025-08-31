public class switch {
    public static void main(String[] args){
        // Switch statement example
                int day = 3;
                // Using switch statement to determine the day of the week
/*  VARIABLE "DAY" IS COMPARED WITH CASE VALUES WHATEVER MATCHES
 THAT BLOCK OF CODE WILL BE EXECUTED */
                switch(day) {
                    case 1:
                        System.out.println("Monday");
                        break;
        
                    case 2:
                        System.out.println("Tuesday");
                        break;
        
                    case 3:
                        System.out.println("Wednesday");
                        break;
        
                    case 4:
                        System.out.println("Thursday");
                        break;
        
                    case 5:
                        System.out.println("Friday");
                        break;
        
                    default:
                        System.out.println("Weekend");
                }
    }
}
