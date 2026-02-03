public class Functions_FactorialOfaNumberN {
      public static int factorial(int N){
            int f=1;
            for(int i=1; i<=N;i++){
                  f=f*i;
            }
            return f;  // factorial of N
      }
      public static void main(String args[]){
            System.out.println(factorial(4));
      }
}
