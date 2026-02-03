import java.util.*;
public class Butterfly_Pattern {
      public static void butterfly(int n){
      //1st half
      //outer
     
      for(int i=1; i<=n; i++){
            // inner 
            //stars -i 
            for(int j=1; j<=i; j++){
                  System.out.print("* ");
            }
            //spaces-2*(n-i)
            for(int j=1; j<=2*(n-i); j++){
                  System.out.print("  ");
            }
            //stars -i
            for(int j=1; j<=i; j++){
                  System.out.print("* ");
            }
            System.out.println();
      }
      // 2nd half
      for(int i=n; i>=1; i--){
              // inner 
            //stars -i 
            for(int j=1; j<=i; j++){
                  System.out.print("* ");
            }
            //spaces-2*(n-i)
            for(int j=1; j<=2*(n-i); j++){
                  System.out.print("  ");
            }
            //stars -i
            for(int j=1; j<=i; j++){
                  System.out.print("* ");
            }
            System.out.println();
            Scanner sc =new Scanner(System.in);
      
  
          
     
}
}
            
      public static void main(String args[]){
           // Scanner sc =new Scanner(System.in);
      
            //System.out.println("do u want continue then press 1 otherwise press 0")
            
             
            butterfly(10);
       
      
      }
      

           
      }
