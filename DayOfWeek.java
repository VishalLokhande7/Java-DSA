import java.util.*;
public class DayOfWeek {
      public static void main(String args[]){
            Scanner sc =new Scanner(System.in);
            System.out.println("Enter the day of week (1-7)");
            int dayofweek=sc.nextInt();
            // Short Circuit &&
            // if-elseif ladder
            if(dayofweek==1){
                  System.out.println("sunday");
            }else if(dayofweek==2){
                  System.out.println("monday");
            }else if(dayofweek==3){
                  System.out.println("tuesday");

            }else if(dayofweek==4){
                  System.out.println("wednesday");

            }else if(dayofweek==5){
                  System.out.println("Thursday");

            }else if(dayofweek==6){
                  System.out.println("Friday");

            }else if(dayofweek==7){
                  System.out.println("Saturday");

            }else{
                  System.out.println("Invalid Number!!!");
            }
      }
      
}
