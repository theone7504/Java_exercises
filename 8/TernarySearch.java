public class TernarySearch {
  static final int UNDEF = -1;

  public static int find(int[] a, int x) {
    return _find(a, 0, a.length-1, x);
  }

  private static int _find(int[] a, int l, int r, int x) {
    if (l>r) return UNDEF ;
    int m = (l+r)/2;
    if (x==a[m]) return m;
    else if (x<a[m]) return _find(a, l, m -1, x);
    else return _find(a, m+1, r, x);
  }

// Binary search splits array in 2, so recursive calls go like log(n) base 2 deep.
// Ternary search splits it into 3 parts, so fewer calls, about log(n) base 3 deep, wich is shorter.
// But binary does 2 comparisons each step (chek equal or less).
// Ternary on the other hand needs up to 4 comparsons (two mids, equal or which side).
// computational  effort differences: log3(n) is ~= 0.63 times log2(n), so ternary steps are shorter by this amount
// but 4 comparisons times 0.63 is 2.52, vs binry's 2 times log2(n).
// So overall ternary takes more effort, ~ 0.25 extra work for the same task.

  public static int ternaryRec(int a[], int x) {
    return ternaryRec(a, 0, a.length - 1, x);
  }

  //Overloaded method (the main logic)
  private static int ternaryRec(int[] a, int left, int right, int x) {
    if (left > right) {
        return UNDEF; //not found
    }

    // Divide range into 3 parts
    int dist = right - left;
    int mid1 = left + dist / 3;
    int mid2 = right - dist / 3;

    // Check split points
    if (x == a[mid1]) return mid1;
    if (x == a[mid2]) return mid2;

    // Recurse into the appropriate third
    if (x < a[mid1]) {
        return ternaryRec(a, left, mid1 - 1, x);
    } else if (x > a[mid2]) {
        return ternaryRec(a, mid2 + 1, right, x);
    } else {
        return ternaryRec(a, mid1 + 1, mid2 - 1, x);
    }
  }

  public static void main(String[] args) {
    //test-datas

    
    //Sorted array is required
    int[] data = { 1, 5, 9, 12, 15, 20, 25, 30, 35, 40, 45, 50 };
    
   // normal case
    int searchKey = 25;
    System.out.println("Binary Search for " + searchKey + ": Index " + find(data, searchKey));
    System.out.println("Ternary Search for " + searchKey + ": Index " + ternaryRec(data, searchKey));

    System.out.println();

    //not found case -> -1 index
    searchKey = 99;
    System.out.println("Binary Search for " + searchKey + ": Index " + find(data, searchKey));
    System.out.println("Ternary Search for " + searchKey + ": Index " + ternaryRec(data, searchKey));
  }
}