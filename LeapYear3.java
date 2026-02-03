import java.util.Scanner;
public class LeapYear3 {
      public static void main(String args[]){
           // Approach 3
           // Using Logical Operator & if 
           Scanner sc =new Scanner(System.in);
           System.out.println("Input the year ");
           int year=sc.nextInt();
           boolean x=(year%4)==0;// leap year 
           boolean y=(year%100)!=0;// leap year 
           boolean z=((year%100)==0) && ((year%400==0));
           if(x && (y||z)){
            System.out.println(year+" is a leap year ");
           }else{
            System.out.println(year+" is not a leap year ");
           }
      }
      
}
