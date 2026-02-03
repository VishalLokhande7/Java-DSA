public class Functions_OverloadingUsingParameters {
      // func to calc sum of 2 nums 
      public static int sum(int a,int b){
            return a+b;
      }
      // func to calc sum of a 3 nums 
      public static int sum(int a,int b,int c ){
            return a+b+c ;

      }
      public static void main(String args[]){
            System.out.println(sum(2,2));
            System.out.println(sum(2,2,2));
      }
      
}
