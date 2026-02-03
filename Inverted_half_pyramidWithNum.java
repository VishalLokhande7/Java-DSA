public class Inverted_half_pyramidWithNum{
      public static void inverted_half_pyramidWithNums(int n){
            for (int i=1 ; i<=n; i++){
                  //inner loop - numbers
                  
                  for( int j=1; j<=n-i+1; j++){
                        System.out.print(j+" ");
                  }
                  System.out.println(  );
            }
      }
      public static void main(String args[]){
            inverted_half_pyramidWithNums(7);
      }
      
}
