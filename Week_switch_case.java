import java.util.*;
public class Week_switch_case {
      public static void main(String[] args){
            Scanner sc =new Scanner(System.in);
            // Input week numbers from user 
            System.out.println("Enter week number (1-7)");
            int week=sc.nextInt();
            switch(week){
                  case 1: System.out.println("Monday");
                  break;
                  case 2: System.out.println("Tuesday");
                  break;
                  case 3: System.out.println("wednesday");
                  break;
                  case 4: System.out.println("Thursday");
                  break;
                  case 5: System.out.println("Friday");
                  break;
                  case 6:System.out.println("Saturday");
                  break;
                  case 7: System.out.println("Sunday");
                  break;
                  default: System.out.println("Invalid number! Please enter week number 1-7");
            }
      }     
}
