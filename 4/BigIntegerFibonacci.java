/**************************************
(2) Use the example fib1(5), to show how the number of calls to this method
grows (“tree recursion”). Formulate an iterative method fib2(n) ... and
show using the example of fib2(5) that fib2 works more efficiently.

-------------------------------------------------------------------------
ib1(5) - Recursive Tree Recursion
The recursive fib1(n) is extremely inefficient becuase it re-calculates the same values many times.
For example, to get fib1(5), the function calls fib1(4) and fib1(3). But to get fib1(4), it also has to call fib1(3) and fib1(2). This means fib1(3) gets calculated twice, fib1(2) gets calculated three times, and so on.
This is exponential growth. The total number of calls for fib1(5) (which is 8) is 15. For fib1(23) (which is 46368), the total calls are 2 * 46368 - 1 = 92735.
fib2(5) - Iterative Efficiency
The iterative fib2(n) is hihgly efficient (it's linear, O(n)). It uses a loop and two variables to remember the previous two values, so it never re-calculates anyhing.
Here's the trace for fib2(5):

Starts with a = 1 (representing fib(0)) and b = 1 (representing fib(1)).
Loop (i = 2): temp = 1 + 1 = 2. Now a becomes 1, b becomes 2.
Loop (i = 3): temp = 1 + 2 = 3. Now a becomes 2, b becomes 3.
Loop (i = 4): temp = 2 + 3 = 5. Now a becomes 3, b becomes 5.
Loop (i = 5): temp = 3 + 5 = 8. Now a becomes 5, b becomes 8.
The loop ends and returns b, which is 8.

This only took 4 simple additoins (n-1 passes), which is far more efficient than the 15 recursive calls needed for fib1(5).
*/
import java.math.*;

public class BigIntegerFibonacci {

    // A static counter for recursive calls, as requested by the exercise
    public static BigInteger fib1Calls = BigInteger.ZERO;

    /**
     * Recursive fibonacci.
     */
    public static BigInteger fib1(int n){
        fib1Calls = fib1Calls.add(BigInteger.ONE);
        // Base case: if x = 0 or x = 1 then 1
        if (n == 0 || n == 1) {
            return BigInteger.ONE;
        }
        // Recursive step: fib(x-2) + fib(x-1)
        else {
            return fib1(n-2).add(fib1(n-1));
        }
    }

    //Iterative fibonacci.
    public static BigInteger fib2(int n){
        // Base case if x = 0 or x = 1 then 1
        if (n == 0 || n == 1) {
            return BigInteger.ONE;
        }

        
        BigInteger a = BigInteger.ONE;
        BigInteger b = BigInteger.ONE;

        // Loop from 2 up to n
        for (int i = 2; i <= n; i++) {
            // temp = f(i-2) + f(i-1)
            BigInteger temp = a.add(b);
            // Shift predecessors for the next loop
            a = b;
            b = temp;
        }

        // After the loop, b holds the final value for f(n)
        return b;
    }

    public static void main(String[] args) {
      // 1. Output the first 15 Fibonacci numbers
      // (Using the efficient fib2, as fib1 is too slow)
      System.out.println("First 15 Fibonacci Numbers:");
      for (int i = 0; i < 15; i++) {
          System.out.println("fib(" + i + ") = " + fib2(i));
      }

      System.out.println("\n\nn = 23 Comparison");
      int n = 23;

      // --- Recursive (fib1) ---
      //reset the counter
      fib1Calls = BigInteger.ZERO;
      BigInteger resultFib1 = fib1(n);
      System.out.println("Recursive fib1(" + n + ") = " + resultFib1);
      System.out.println("Total recursive calls: " + fib1Calls); // Will be 92735

      // --- Iterative (fib2) ---
      BigInteger resultFib2 = fib2(n);
      int loopPasses = (n > 1) ? n - 1 : 0;
      System.out.println("Iterative fib2(" + n + ") = " + resultFib2);
      System.out.println("Total loop passes: " + loopPasses);
    }
}