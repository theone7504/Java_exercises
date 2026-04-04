public class RecursiveFunction2 {
   public static int marge(int n) {
	if(n == 0) return 1;
   else return(n - homer(marge(n - 1)));
   }

   public static int homer(int n) {
	if(n == 0) return 0;
   else return( n - marge(homer(n-1)));
      	
   }

   public static boolean dispute(int n) {
	return !(marge(n) == homer(n));
   }

   public static int[] differenceDisputes(int x) {
         int[] differences = new int[x];

         int countFound = 0;       
         int currentYear = 0;      
         int lastDisputeYear = -1; //we haven't found the first dispute yet

         while (countFound < x) {
            
            if (dispute(currentYear)) {
                  // We found a dispute!
                  
                  //if this isn't the first dispute ever found (Year 0),we record the gap
                  if (lastDisputeYear != -1) {
                     int gap = currentYear - lastDisputeYear;
                     differences[countFound] = gap;
                     countFound++;
                  }
                  lastDisputeYear = currentYear;
            }
            
            currentYear++;
         }
         return differences;
      }

   public static void main(String args[]) {
       //int[] years = differenceDisputes(20); too complex
      int[] years = differenceDisputes(10);
       System.out.print("first 10 differences: ");
       for (int i = 0; i < years.length; i++) {
           System.out.print(years[i] + " ");
       }
       System.out.println();
       System.out.println("Copper Wedding (Year 7) Dispute? " + dispute(7));
   }
}