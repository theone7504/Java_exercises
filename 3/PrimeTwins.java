import java.util.Arrays;
public class PrimeTwins {
//---------------------------------------------------------------------------//
  public static boolean isPrime(int n){//boolean isprime
    for(int i = 2; i<n; i++){
      if(n%i == 0){
        return false;
      }
    }
    return true;
  }
  public static int[][] primeTwins(int amount) {
    int print = amount;
    int[][] twins = new int[amount][2]; // an amount-list of ordered pairs aka amount*2 matrix
    int i=0;
    int index =0;
      while(amount>0){
        if(isPrime(i+2)&&isPrime(i+4)){//if n and n + 2 are both primes then create a pair starting from 2 and 4.. 3 and 5 ... and so on
            int[] pair = {i+2,i+4}; // i here is a counter starting from 0..  0 1 2 3 ...
            twins[index] = pair;
            amount--; // reducing the amount only if we found a pair..
            index ++; // moving in the big array only after appending a pair
          }
          i++;
      }
    
    for(int j = 0; j<print; j++){
      System.out.println(Arrays.toString(twins[j]));
    }
    
  return twins;
  }

//---------------------------------------------------------------------------//
  public static void main(String[] args) {
    int[][] twins = primeTwins(2);
  }
}
