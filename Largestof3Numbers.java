import java.util.*;
public class Largestof3Numbers {
      public static void main(String args[]){
            Scanner sc =new Scanner(System.in);
            System.out.println("enter A :");
            int A=sc.nextInt();
            System.out.println("enter B");
            int B=sc.nextInt();
            System.out.println("enter C");
            int C=sc.nextInt();
            if((A>=B) && (A>=C)){
                  System.out.println("Largest is A= "+A);
            }else if(B>=C){
                  System.out.println("Largest is B= "+B);
            }else{
                  System.out.println("Largest is C= "+C);
            }

      }
}
