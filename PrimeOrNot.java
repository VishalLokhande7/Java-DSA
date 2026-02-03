 import java.util.*;
 public class PrimeOrNot {
      public static void main(String args[]){
            int n;
            System.out.println("Enter the value to check for?");
            Scanner sc = new Scanner(System.in);
            n =sc.nextInt();
            int flag=1;
            for(int i=2; i<n; i++){
                  if(n%i==0){
                        flag=0;
                        break;
                  }
            }
            if(flag==1){
                  System.out.println(n+ " is a prime number ");
            }else{
                  System.out.println(n+" is not a prime number  ");
            }
      }
      
}
