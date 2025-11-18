public class DecimalToDual {

//---------------------------------------------------------------------------//
  public static String transformDual(int dec) {
    String result = "";
    
    while (dec > 0) {
      int remainder = dec % 2;       
      result = remainder + result;
      dec = dec / 2;                    
    }
    
    return result;
  }

//---------------------------------------------------------------------------//
  public static void main(String[] args) {
    System.out.println(transformDual(13)); 
    System.out.println(transformDual(1));   // 1
    System.out.println(transformDual(2));   // 10
    System.out.println(transformDual(8));   // 1000
    System.out.println(transformDual(255)); // 11111111
  }
}
