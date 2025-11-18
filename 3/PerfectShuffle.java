import java.util.Arrays;
public class PerfectShuffle {
//---------------------------------------------------------------------------//
  public static int[] interleave(int[] a1, int[] a2) {
    int l = a1.length + a2.length;
    int[] shaffeled = new int[l];
    int i1=0;//a1 index
    int i2=0;//a2 index
    for(int i = 0; i<l; i += 2){//even loop
      shaffeled[i] = a1[i1];
      i1++;
    }
    for(int i = 1; i<l; i += 2){//odd loop
      shaffeled[i] = a2[i2];
      i2++;
    }    
    return shaffeled;
  }

//---------------------------------------------------------------------------//
  public static int[] perfectShuffle(int[] a) {
    int l=a.length;
    if(l%2 != 0){
      return a;
    }
    else{
      int[] arr1 = new int[l/2];
      int[] arr2 = new int[l/2];
      for(int i=0; i<(l/2);i++){
        arr1[i] = a[i];//starting from the start
        arr2[i] = a[l+i-(l/2)];//starting from the middle
      }
      return interleave(arr1, arr2);
    }
    
  }

//---------------------------------------------------------------------------//
  public static int shuffleNumber(int n) {//If a deck of cards is perfectly shuffled often enough, it will return to its original order.
    if(n%2 != 0){
      return -1;
    }
    else{
      int[] nums = new int[n];
      for(int i = 0; i<n; i++){
        nums[i] = i;
      }
      int result = 0;
      int[] original = Arrays.copyOf(nums, n);
      while(true){
        nums = perfectShuffle(nums);
        result++;
        boolean is_equal = false;
        is_equal = Arrays.equals(original,nums);
        if (is_equal){
          return result;
        }
      }
    }
    
  }

//---------------------------------------------------------------------------//
  public static void main(String[] args) {
    int[] a = {1,2,3,4};
    System.out.println((Arrays.toString(perfectShuffle(a))));
    System.out.println(shuffleNumber(52));
  }
}
