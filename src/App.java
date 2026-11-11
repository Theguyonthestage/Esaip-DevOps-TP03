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

  }

}
