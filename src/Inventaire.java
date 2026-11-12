public class App {

  public static void main(String[] args) {
    System.out.println("Inventaire : 0 article");

    public void printOutput(String input){

      System.out.println("This is your input " + input);

    }

    public static long factorial(int n) {
      if (n == 0) {
        return 1L;
      } else {
        long product = 1L;

        for(int i = 1; i <= n; ++i) {
          product *= (long)i;
        }

        return product;
      }

      public static int fibonacci(int n) {
        int f0 = 0;
        int f1 = 1;
        int fn = 0;
        if (n <= 1) {
          return n;
        } else {
          for(int i = 2; i <= n; ++i) {
            fn = f0 + f1;
            f0 = f1;
            f1 = fn;
          }

          return fn;
        }

  }
// Testing git diff

}
