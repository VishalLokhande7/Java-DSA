import java.util.*;
public class LeapYear2 {
      // Approach 2
      // Using Ternary Operator
      public static void main(String args[]){
            System.out.println("enter year");
            Scanner sc =new Scanner(System.in);
            int year =sc.nextInt();
      
      boolean isLeapYear= (year%4)==0?(year%100)==0?(year%400)==0?true:false:true :false ;
      if(isLeapYear){
            System.out.println("This is a leap year");
      }else{
            System.out.println("It's not a leap year ");
      }
}
}