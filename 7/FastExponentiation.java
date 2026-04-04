/********************************************************
  Hier bitte Antwort zu Teil (1) als Kommentar einfuegen
  yes it works!
********************************************************/

public class FastExponentiation {
   static int iterative_counter = 0;
   static int counter = 0;

   public static double fastPotRek(double x, int n){
      if(n == 0){
         counter++;
         return 1;
      }
      else if(n%2 == 0){
         counter++;
         return fastPotRek(x*x, n/2);
      }
      else {
         counter++;
         return x*fastPotRek(x, n-1);
      }
   }

   public static double fastPotIter(double x, int n){
      double result = 1;
      
      if(n == 0){
         return 1;
      }

      while(n > 0){
         iterative_counter++;
         
         if(n%2 == 0){

            x = x * x;
            n = n / 2;
         }
         else{
            result = result * x;
            n--;
         }

      }
      return result;
   }

   public static void main(String[] args) {
      //Recursive
      counter = 0;
      System.out.println("2 power 9 equals " + fastPotRek(2, 13));
      System.out.println("number of recursive calls: " + counter);
      
      System.out.println();
      System.out.println();
      System.out.println();

      // iterative
      iterative_counter = 0;
      System.out.println("2 power 9 equals " + fastPotIter(2, 13));
      System.out.println("number of iterations: " + iterative_counter);
   }
}