import java.util.*;
public class Check_if_pass_or_fail {
      public static void main(String args[]){
            //Do it : With the help of ternary operator
            int marks =91;
            Scanner sc = new Scanner(System.in);
          //  System.out.println("enter marks");
           // int marks=sc.nextInt();
            String ReportCard = marks>=33?"Pass":"Fail";
            System.out.println(ReportCard);
             
      }
}
