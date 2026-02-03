import java.util.*;
public class FunctionsWithParameters {
      public static int calculateSum(int num1,int num2){// Parameters or Formal Parameters
            int sum = num1 +num2;
            //System.out.println("sum is :"+ sum);
            return sum;

      }
      public static void main(String args[]){
            Scanner sc =new Scanner(System.in);
            int a=sc.nextInt();
            int b=sc.nextInt();
            int sum= calculateSum(a,b);// Argument or Actual Parameters
            System.out.println("sum is : "+sum);
      }
}