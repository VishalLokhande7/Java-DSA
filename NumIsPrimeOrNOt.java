import java.util.*;
public class NumIsPrimeOrNOt{
     public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
      int n =sc.nextInt();
      
        // System.out.println("please enter number from 2 onwards");

      if(n==2){
            System.out.println(n+"is prime");

      }else{
            boolean isPrime= true;
            for (int i=1; i<=Math.sqrt(n);i++){
                  if(n%i==0){
                        isPrime=false;

                  }

            }
            if(isPrime==true){
                  System.out.println(n+" is prime");
            }else{
                  System.out.println(n+"is not prime");
            }
      }

     }
}

