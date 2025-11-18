public class RandomIntArray {
//---------------------------------------------------------------------------//
  public static int[] createRandom(int n) {
    int[] nums = new int[n];
    for (int i = 0; i < n ; i++ ){
      nums[i] = 5 + (int)(95*Math.random());
    }
    return nums;
  }

//---------------------------------------------------------------------------//
  public static String toString(int[] a) {
    String result = "[";
    for (int i = 0; i < a.length; i++) {
        result += a[i];
        if (i < a.length - 1) {
            result += ", ";
        }
    }
    result += "]";
    return result;
}


//---------------------------------------------------------------------------//
  public static int posMin(int[] a) {
            int min = a[0];
            int min_index = 0;
            for (int i = 1; i < a.length; i++) {
              if (a[i] < min) {
                min = a[i];
                min_index = i;
              }
            }
  return min_index;

  }

//---------------------------------------------------------------------------//
  public static void swap(int[] a) {
    
    int temp = a[0];
    a[0] = a[a.length - 1];
    a[a.length - 1] = temp;
  }

  public static void main(String[] args) {
    int[] arr = createRandom(10);
    System.out.println("Array: " + toString(arr));
    System.out.println("Min at index: " + posMin(arr));
    swap(arr);
    System.out.println("After swap: " + toString(arr));
}


  }