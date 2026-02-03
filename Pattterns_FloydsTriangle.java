public class Pattterns_FloydsTriangle {
      public static void FloydsTriangle(int n){
            //outer 
            int counter =1;
            for(int i=1; i<=n; i++){
                  // counter be printed
                  for(int j=1; j<=i;j++){
                        System.out.print(counter +"   "  );
                        counter++;

                  }
                  System.out.println();
            }

      }
      public static void main(String args[]){
            FloydsTriangle(7);
      }
}
