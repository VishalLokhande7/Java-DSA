import java.util.*;
public class PrintSumOfFirst_n_natural_numbers {
      public static void main(String main[]){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int sum=0;
            int i=1;
            while(i<=n){
                  sum+=i;
                  i++;
            }
            System.out.println("sum is : "+sum);
      }
}
