import java.util.*;
class palindrome{
    public static void main(String[] args){
     String st = "Harisai";
     String ss = st.toLowerCase();
     boolean ispalindrome = true;
     int left = 0;
     int right = ss.length() - 1;
     while(left<right){
     if(ss.charAt(left) != ss.charAt(right)){
        ispalindrome = false;
        break;
     }
        left++;
        right--;
   }
     if(ispalindrome == true){
        System.out.println("PALINDROME");
     }else {
      System.out.println(" NOT A PALINDROME");
     }
    }
}